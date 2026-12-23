package com.lovish.logistic.platform.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.lovish.logistic.platform.dto.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	// ===================== SECURITY (403 / 401) =====================

	// Handles BOTH your custom AccessDeniedException (same package, no import)
	// and Spring Security's AccessDeniedException (thrown by @PreAuthorize).
	@ExceptionHandler({ AccessDeniedException.class, org.springframework.security.access.AccessDeniedException.class })
	public ResponseEntity<ErrorResponse> handleAccessDenied(Exception ex, HttpServletRequest request) {

		log.warn("Access denied on {}: {}", request.getRequestURI(), ex.getMessage());

		return buildResponse(HttpStatus.FORBIDDEN, "Access Denied",
				"You do not have permission to access this resource", request, null);
	}

	// Spring Security authentication failures thrown inside controller/service
	// layer
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<ErrorResponse> handleAuthentication(AuthenticationException ex, HttpServletRequest request) {

		log.warn("Authentication failed on {}: {}", request.getRequestURI(), ex.getMessage());

		return buildResponse(HttpStatus.UNAUTHORIZED, "Unauthorized", "Authentication is required", request, null);
	}

	// InvalidCredentialsException
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ErrorResponse> handleInvalidCredentials(InvalidCredentialsException ex,
			HttpServletRequest request) {

		log.warn("Invalid credentials: {}", ex.getMessage());

		return buildResponse(HttpStatus.UNAUTHORIZED, "Invalid Credentials", ex.getMessage(), request, null);
	}

	// UnauthorizedException
	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<ErrorResponse> handleUnauthorized(UnauthorizedException ex, HttpServletRequest request) {

		log.warn("Unauthorized: {}", ex.getMessage());

		return buildResponse(HttpStatus.UNAUTHORIZED, "Unauthorized", ex.getMessage(), request, null);
	}

	// ===================== 400 BAD REQUEST =====================

	// InvalidConditionException
	@ExceptionHandler(InvalidConditionException.class)
	public ResponseEntity<ErrorResponse> handleInvalidCondition(InvalidConditionException ex,
			HttpServletRequest request) {

		log.warn("Invalid condition provided: {}", ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Invalid Condition", ex.getMessage(), request, null);
	}

	// InvalidTradingSymbolException
	@ExceptionHandler(InvalidTradingSymbolException.class)
	public ResponseEntity<ErrorResponse> handleInvalidTradingSymbol(InvalidTradingSymbolException ex,
			HttpServletRequest request) {

		log.warn("Invalid trading symbol provided: {}", ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Invalid Trading Symbol", ex.getMessage(), request, null);
	}

	// BadRequestException
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex, HttpServletRequest request) {

		log.warn("Bad Request: {}", ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request, null);
	}

	// IllegalArgumentException
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegal(IllegalArgumentException ex, HttpServletRequest request) {

		log.warn("Bad request: {}", ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request, null);
	}

	// @Valid on request body
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex,
			HttpServletRequest request) {

		Map<String, String> errors = new HashMap<>();

		for (FieldError error : ex.getBindingResult().getFieldErrors()) {
			errors.put(error.getField(), error.getDefaultMessage());
		}

		log.warn("Validation failed: {}", errors);

		return buildResponse(HttpStatus.BAD_REQUEST, "Validation Failed", "Input validation error", request, errors);
	}

	// @Validated on path/query params
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex,
			HttpServletRequest request) {

		Map<String, String> errors = new HashMap<>();

		ex.getConstraintViolations().forEach(v -> errors.put(v.getPropertyPath().toString(), v.getMessage()));

		log.warn("Constraint violation: {}", errors);

		return buildResponse(HttpStatus.BAD_REQUEST, "Validation Failed", "Input validation error", request, errors);
	}

	// Malformed JSON / unreadable body
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleUnreadableBody(HttpMessageNotReadableException ex,
			HttpServletRequest request) {

		log.warn("Malformed request body: {}", ex.getMessage());

		return buildResponse(HttpStatus.BAD_REQUEST, "Malformed Request", "Request body is missing or invalid", request,
				null);
	}

	// Missing query parameter
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorResponse> handleMissingParam(MissingServletRequestParameterException ex,
			HttpServletRequest request) {

		log.warn("Missing request parameter: {}", ex.getParameterName());

		return buildResponse(HttpStatus.BAD_REQUEST, "Missing Parameter",
				"Required parameter '" + ex.getParameterName() + "' is missing", request, null);
	}

	// Type mismatch (e.g. text where a number is expected)
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex,
			HttpServletRequest request) {

		log.warn("Type mismatch for parameter: {}", ex.getName());

		return buildResponse(HttpStatus.BAD_REQUEST, "Type Mismatch", "Invalid parameter type", request, null);
	}

	// ===================== 404 NOT FOUND =====================

	// HistoricalDataNotFoundException
	@ExceptionHandler(HistoricalDataNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleHistoricalDataNotFound(HistoricalDataNotFoundException ex,
			HttpServletRequest request) {

		log.warn("Historical data not found: {}", ex.getMessage());

		return buildResponse(HttpStatus.NOT_FOUND, "Historical Data Not Found", ex.getMessage(), request, null);
	}

	// UserNotFoundException
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex, HttpServletRequest request) {

		log.warn("User not found: {}", ex.getMessage());

		return buildResponse(HttpStatus.NOT_FOUND, "User Not Found", ex.getMessage(), request, null);
	}

	// StockNotFoundException
	@ExceptionHandler(StockNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleStockNotFound(StockNotFoundException ex, HttpServletRequest request) {

		log.warn("Stock not found: {}", ex.getMessage());

		return buildResponse(HttpStatus.NOT_FOUND, "Stock Not Found", ex.getMessage(), request, null);
	}

	// ResourceNotFoundException
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {

		log.warn("Resource not found: {}", ex.getMessage());

		return buildResponse(HttpStatus.NOT_FOUND, "Resource Not Found", ex.getMessage(), request, null);
	}

	// Unknown URL (Spring 6.1+)
	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<ErrorResponse> handleNoResource(NoResourceFoundException ex, HttpServletRequest request) {

		log.warn("No endpoint found: {}", request.getRequestURI());

		return buildResponse(HttpStatus.NOT_FOUND, "Not Found", "The requested endpoint does not exist", request, null);
	}

	// ===================== 405 / 415 =====================

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ErrorResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex,
			HttpServletRequest request) {

		log.warn("Method not supported: {}", ex.getMethod());

		return buildResponse(HttpStatus.METHOD_NOT_ALLOWED, "Method Not Allowed",
				"HTTP method '" + ex.getMethod() + "' is not supported for this endpoint", request, null);
	}

	@ExceptionHandler(HttpMediaTypeNotSupportedException.class)
	public ResponseEntity<ErrorResponse> handleMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex,
			HttpServletRequest request) {

		log.warn("Unsupported media type: {}", ex.getContentType());

		return buildResponse(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Unsupported Media Type",
				"Content type is not supported", request, null);
	}

	// ===================== 409 CONFLICT =====================

	// DuplicateResourceException
	@ExceptionHandler(DuplicateResourceException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateResource(DuplicateResourceException ex,
			HttpServletRequest request) {

		log.warn("Duplicate resource: {}", ex.getMessage());

		return buildResponse(HttpStatus.CONFLICT, "Duplicate Resource", ex.getMessage(), request, null);
	}

	// EmailAlreadyExistsException
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailAlreadyExists(EmailAlreadyExistsException ex,
			HttpServletRequest request) {

		log.warn("Email already exists: {}", ex.getMessage());

		return buildResponse(HttpStatus.CONFLICT, "Email Already Exists", ex.getMessage(), request, null);
	}

	// UsernameAlreadyExistsException
	@ExceptionHandler(UsernameAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleUsernameAlreadyExists(UsernameAlreadyExistsException ex,
			HttpServletRequest request) {

		log.warn("Username already exists: {}", ex.getMessage());

		return buildResponse(HttpStatus.CONFLICT, "Username Already Exists", ex.getMessage(), request, null);
	}

	// MongoDB unique index violation
	@ExceptionHandler(DuplicateKeyException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateKey(DuplicateKeyException ex, HttpServletRequest request) {

		log.warn("Duplicate key: {}", ex.getMessage());

		return buildResponse(HttpStatus.CONFLICT, "Duplicate Resource",
				"A record with the same unique value already exists", request, null);
	}

	// ===================== 5xx =====================

	// BrokerApiException
	@ExceptionHandler(BrokerApiException.class)
	public ResponseEntity<ErrorResponse> handleBrokerApiException(BrokerApiException ex, HttpServletRequest request) {

		log.error("Broker API failure occurred: {}", ex.getMessage(), ex);

		return buildResponse(HttpStatus.BAD_GATEWAY, "Broker API Error", ex.getMessage(), request, null);
	}

	// MarketDataUnavailableException
	@ExceptionHandler(MarketDataUnavailableException.class)
	public ResponseEntity<ErrorResponse> handleMarketDataUnavailable(MarketDataUnavailableException ex,
			HttpServletRequest request) {

		log.error("Market data service unavailable: {}", ex.getMessage());

		return buildResponse(HttpStatus.SERVICE_UNAVAILABLE, "Market Data Unavailable", ex.getMessage(), request, null);
	}

	// DB Errors
	@ExceptionHandler(DataAccessException.class)
	public ResponseEntity<ErrorResponse> handleDb(DataAccessException ex, HttpServletRequest request) {

		log.error("Database error", ex);

		return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Database Error", "Unable to process database request",
				request, null);
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException ex, HttpServletRequest request) {

		HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());

		return buildResponse(status, status.getReasonPhrase(),
				ex.getReason() != null ? ex.getReason() : status.getReasonPhrase(), request, null);
	}

	// Global Fallback (keep this last)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGlobal(Exception ex, HttpServletRequest request) {

		log.error("Unhandled exception", ex);

		return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "Something went wrong", request,
				null);
	}

	// ===================== COMMON BUILDER =====================

	private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String error, String message,
			HttpServletRequest request, Map<String, String> validationErrors) {

		ErrorResponse response = new ErrorResponse(Instant.now(), status.value(), error, message,
				request.getRequestURI(), validationErrors);

		return ResponseEntity.status(status).body(response);
	}
}