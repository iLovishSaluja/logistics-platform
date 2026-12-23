# 🚚 Logistics Platform
### Production-Oriented Logistics & Shipment Management Backend
<p align="center">

A modular logistics and shipment management backend built with **Java 17**, **Spring Boot 3.2.5**, **Spring Security**, and **MongoDB**. The platform covers customer authentication, shipment creation and tracking, server-side pricing, hub operations, delivery-agent workflows, OTP-verified delivery, failed-delivery handling, automatic assignment, online payments, Cash on Delivery (COD), invoices, ratings, audit logs, search and pagination, analytics, and CSV report exports.

</p>
<p align="center">

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-Enabled-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![MongoDB](https://img.shields.io/badge/MongoDB-Database-47A248?style=for-the-badge&logo=mongodb&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</p>
<p align="center">

![JWT](https://img.shields.io/badge/JWT-Authentication-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)
![Google OAuth 2.0](https://img.shields.io/badge/Google-OAuth%202.0-4285F4?style=for-the-badge&logo=google&logoColor=white)
![Razorpay](https://img.shields.io/badge/Razorpay-Payments-0C2451?style=for-the-badge)
![REST API](https://img.shields.io/badge/REST-API-02569B?style=for-the-badge)
![Postman](https://img.shields.io/badge/Postman-API%20Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

</p>

---
## 📖 Table of Contents
- [Project Overview](#-project-overview)
- [Project Status](#-project-status)
- [Technology Stack](#-technology-stack)
- [Architecture](#-architecture)
- [Core Modules](#-core-modules)
- [Authentication and Authorization](#-authentication-and-authorization)
- [User Roles](#-user-roles)
- [Shipment Management](#-shipment-management)
- [Shipment Lifecycle](#-shipment-lifecycle)
- [Pricing Engine](#-server-side-pricing-engine)
- [Hub Management](#-hub-management)
- [Assignment and Workload Balancing](#-assignment-and-workload-balancing)
- [Delivery Agent Workflow](#-delivery-agent-workflow)
- [Failed Delivery Handling](#-failed-delivery-handling)
- [Tracking](#-shipment-tracking)
- [Payments and COD](#-payments-and-cod)
- [Invoices](#-invoice-management)
- [Ratings and Feedback](#-ratings-and-feedback)
- [Audit Logs](#-audit-logs)
- [Search, Filtering, and Pagination](#-search-filtering-and-pagination)
- [Analytics and Reports](#-analytics-and-reports)
- [Notifications](#-notification-system)
- [Security](#-security-architecture)
- [Validation and Error Handling](#-validation-and-error-handling)
- [Data Model](#-data-model-overview)
- [API Reference](#-api-reference)
- [Local Setup](#-local-setup)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [Testing](#-testing)
- [Postman Workflow](#-postman-testing-workflow)
- [Troubleshooting](#-troubleshooting)
- [Deployment Notes](#-deployment-notes)
- [Roadmap](#-remaining-work-and-roadmap)
- [Contributing](#-contributing)
- [Author](#-author)

---
## 📌 Project Overview
The Logistics Platform is a backend system for managing parcel movement from shipment creation to final delivery. It models the operational responsibilities of customers, administrators, hub operators, and delivery agents. The backend exposes REST APIs for each role and protects sensitive operations through Spring Security and method-level authorization. Shipment state, assignment state, payment state, COD collection state, and COD settlement state are handled as related but distinct business concepts.
### 🎯 Project Objectives
- Provide secure local authentication and Google OAuth 2.0 login.
- Allow customers to create, estimate, update, cancel, and track shipments.
- Calculate shipment prices on the server.
- Allow administrators to configure pricing and manage hubs.
- Support hub-based shipment receiving, dispatch, and assignment.
- Assign delivery agents manually or through workload-aware assignment logic.
- Enforce shipment ownership and operational permissions.
- Verify final delivery through OTP validation.
- Record failed delivery attempts and support controlled retry workflows.
- Support online payments through Razorpay integration.
- Support COD collection and administrator settlement workflows.
- Generate and retrieve shipment invoices.
- Allow eligible customers to rate delivered shipments.
- Maintain audit and assignment history records.
- Provide paginated shipment search and administrative filters.
- Provide administrative analytics and downloadable CSV reports.
- Provide in-app notification records and notification management APIs.
### 🧭 Scope
This repository contains the backend application. A customer-facing or staff-facing frontend is not included in the current project ZIP. Real external notification delivery is the remaining backend integration task. The README distinguishes implemented backend functionality from those two remaining deliverables.

---
## 📊 Project Status
### Status Legend
| Status | Meaning |
|---|---|
| ✅ Completed | Backend functionality is implemented in the current project source. |
| 🟡 Integration pending | Application-level groundwork exists, but an external provider or production integration remains. |
| ⏳ Pending | Not included in the current backend project. |
### Current Completion Snapshot
| Area | Status | Notes |
|---|---|---|
| Authentication and authorization | ✅ Completed | Local authentication, JWT security, Google OAuth2 configuration, role-based access. |
| Customer shipment operations | ✅ Completed | Create, retrieve, update, cancel, estimate, track, and view shipment history. |
| Pricing configuration | ✅ Completed | Admin-managed pricing configuration and server-side estimates. |
| Hub management | ✅ Completed | Hub CRUD, activation state, operator and agent association. |
| Hub operator operations | ✅ Completed | Assignment, reassignment, retry, receiving, dispatch, and automatic-assignment toggle. |
| Delivery-agent operations | ✅ Completed | Assignment response, delivery lifecycle, OTP verification, failed delivery, COD collection. |
| Tracking and history | ✅ Completed | Tracking lookup and tracking history. |
| Online payment | ✅ Completed | Razorpay order, verification, payment retrieval, refund endpoint, webhook endpoint. |
| COD workflow | ✅ Completed | Collection, pending settlement, settlement action, and settlement report. |
| Invoice management | ✅ Completed | Invoice creation/retrieval and invoice lookup APIs. |
| Ratings and feedback | ✅ Completed | Customer rating APIs and admin rating/statistics APIs. |
| Audit logs | ✅ Completed | Audit log model, repository, service, and operational event integration. |
| Search and pagination | ✅ Completed | Customer pagination and admin multi-filter search. |
| Analytics | ✅ Completed | Dashboard, shipment, payment/revenue, and date-wise analytics. |
| CSV report export | ✅ Completed | Dashboard, shipment, payment, trend, and COD settlement exports. |
| In-app notifications | ✅ Implemented | Notification persistence and customer notification APIs. |
| Real email/SMS/push delivery | 🟡 Pending | External notification provider integration and production delivery configuration remain. |
| Frontend | ⏳ Pending | UI is not part of the current backend repository. |
### Important Project Status Note
The backend feature set is treated as complete for the current development milestone, except real external notification delivery. The notification database model and in-app notification endpoints are already present. The frontend is a separate remaining deliverable. Do not interpret the notification status as meaning that all notification-related code is absent.

---

## 🧭 Development Phases (1–22)

| Phase | Features Added | Not Yet Included |
|---|---|---|
| 1 — Project Foundation and Authentication | Spring Boot, Maven, MongoDB, user roles, local login, Google OAuth, password hashing, JWT, CORS. | Refresh-token endpoint. |
| 2 — Shipment Core | Shipment model, DTO validation, tracking numbers, create, view, update, cancel, ownership checks, error handling. | — |
| 3 — Pricing Engine | Base, weight and distance charges, priority multipliers, COD fee, price estimate, admin configuration, server-side pricing. | — |
| 4 — Tracking History | Status events with time, location, description and user, tracking history API. | — |
| 5 — Shipment Status Engine | Validated status transitions, rejection of invalid changes. | — |
| 6 — Hub Management | Create, view, update and deactivate hubs, operator assignment, origin and destination hubs, receive and dispatch. | Hub search, hub inventory. |
| 7 — Delivery Agent System | Agent role and login, hub association, assigned shipments, accept, reject, statistics. | Agent profile, availability, dedicated daily queue. |
| 8 — Shipment Assignment | Manual, automatic and emergency assignment, reassignment, workload balancing, history. | Unassign shipment. |
| 9 — Delivery Workflow | Pickup, transit, out for delivery, OTP-verified delivery. | Signature or photo proof, live agent status. |
| 10 — Failed Delivery and Returns | Failure reasons, delivery attempts, retry, pickup from hub, returned status. | Rescheduling. |
| 11 — Cash on Delivery | COD amount, collection with amount validation, settlement, settlement report. | — |
| 12 — Online Payment | Razorpay orders, payment verification, refunds, webhooks. | — |
| 13 — Customer Features | Paginated shipment list, status filter, tracking history, invoices, ratings, in-app notifications. | Profile management, change password, forgot password. |
| 14 — Admin System | Hub and pricing management, shipment search, emergency assignment, COD settlement, reports. | User and role management, emergency status override, audit log viewer. |
| 15 — Hub Operator | Hub ownership checks, receive, dispatch, assign, reassign, retry, pickup from hub. | Incoming shipment view, hub inventory, hub dashboard. |
| 16 — Notifications | In-app notifications for shipment, assignment, failed delivery, and OTP events. | Real email, SMS, and push delivery. |
| 17 — Invoice and Receipt | Invoice generation, numbering, snapshots, and lookup. | PDF generation and download. |
| 18 — Rating and Feedback | One rating per delivered shipment by its owner, admin statistics. | — |
| 19 — Reports and Analytics | Dashboard, shipment, revenue, trend, and COD reports with CSV export. | Average delivery time, hub performance. |
| 20 — Audit Logs | Dedicated audit log recorded from operational services. | — |
| 21 — Search and Filtering | Admin multi-filter search, customer pagination, MongoDB indexes. | — |
| 22 — Production Engineering | Security, validation, exception handling, logging, service tests. | Swagger, Docker, deployment, wider test coverage, security hardening. |

---
## 🛠️ Technology Stack
| Technology | Usage |
|---|---|
| ![Java 17](https://img.shields.io/badge/Java_17-ED8B00?logo=openjdk&logoColor=white) | Application language and runtime target. |
| ![Spring Boot](https://img.shields.io/badge/Spring_Boot_3.2.5-6DB33F?logo=springboot&logoColor=white) | Backend application framework. |
| ![Spring Web](https://img.shields.io/badge/Spring_Web-6DB33F?logo=spring&logoColor=white) | REST controllers and HTTP handling. |
| ![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?logo=springsecurity&logoColor=white) | Authentication and authorization. |
| ![Spring Data MongoDB](https://img.shields.io/badge/Spring_Data_MongoDB-6DB33F?logo=spring&logoColor=white) | MongoDB persistence and repository access. |
| ![MongoDB](https://img.shields.io/badge/MongoDB-47A248?logo=mongodb&logoColor=white) | Primary document database. |
| ![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white) | Stateless API authentication. |
| ![OAuth 2.0](https://img.shields.io/badge/OAuth_2.0_Client-4285F4?logo=google&logoColor=white) | Google login integration. |
| ![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white) | Dependency management and build lifecycle. |
| ![Jakarta Validation](https://img.shields.io/badge/Jakarta_Validation-F89820?logo=jakartaee&logoColor=white) | Request validation. |
| ![Actuator](https://img.shields.io/badge/Spring_Boot_Actuator-6DB33F?logo=springboot&logoColor=white) | Application health and monitoring dependency. |
| ![Razorpay](https://img.shields.io/badge/Razorpay_1.4.10-0C2451?logo=razorpay&logoColor=white) | Online payment integration. |
| ![JUnit 5](https://img.shields.io/badge/JUnit_5-25A162?logo=junit5&logoColor=white) | Automated testing. |
| ![Spring Security Test](https://img.shields.io/badge/Spring_Security_Test-6DB33F?logo=springsecurity&logoColor=white) | Security-focused test support. |
| ![Postman](https://img.shields.io/badge/Postman-FF6C37?logo=postman&logoColor=white) | Manual API verification. |
### Build Configuration
The Maven project uses the Spring Boot parent version `3.2.5`. The Java compiler target is configured through the Maven property `java.version` with value `17`. The Maven artifact is named `logistics-platform`. The application name is `logistics-platform`. The configured HTTP server port is `8081`.

---
## 🏗️ Architecture
The project follows a layered modular-monolith architecture. The application is deployed as one Spring Boot service while keeping responsibilities separated by package and service boundary.
### High-Level Request Flow
```text
Client / Postman
       |
       v
REST Controller
       |
       v
Spring Security Filter Chain
       |
       v
Service Layer
       |
       +------> Validation and Business Rules
       |
       +------> Repository Layer
       |              |
       |              v
       |           MongoDB
       |
       +------> External Integrations
                      |
                      +---- Razorpay
                      +---- Google OAuth2
                      +---- Future real notification provider
```
### Layer Responsibilities
| Layer | Responsibility |
|---|---|
| Controller | Maps HTTP requests, validates request bodies, and returns HTTP responses. |
| Service | Implements business rules, ownership checks, lifecycle transitions, and orchestration. |
| Repository | Reads and writes MongoDB documents. |
| Entity | Represents persisted domain objects. |
| DTO | Defines request and response payloads. |
| Mapper | Converts between entities and DTOs where applicable. |
| Security | Authenticates requests and enforces role-based access. |
| Exception | Converts application errors into consistent API responses. |
| Config | Configures security, JWT, OAuth2, CORS, and payment integration. |
### Architectural Principles
- Keep controllers thin.
- Keep business rules inside services.
- Avoid trusting client-supplied prices.
- Validate ownership before allowing customer-specific operations.
- Validate hub responsibility before hub-level operations.
- Keep shipment status separate from assignment and payment statuses.
- Use DTOs instead of exposing persistence objects as API contracts.
- Protect administrative endpoints with role checks.
- Keep integration secrets outside source control.
- Prefer explicit state transitions over arbitrary status updates.
### Modular Monolith Design
The application is one deployable backend service. Modules are separated by domain responsibilities rather than by separate deployable microservices. This keeps local development and testing manageable. It also leaves room to extract high-volume capabilities into separate services later if operational needs justify that complexity.

---
## 🧩 Core Modules
| Module | Main responsibility |
|---|---|
| Authentication | Registration, login, JWT, and Google OAuth2. |
| User management | User identity, roles, and staff relationships. |
| Shipment | Shipment creation, update, cancellation, retrieval, and lifecycle. |
| Pricing | Server-side estimate and active pricing configuration. |
| Hub | Hub management and hub staff relationships. |
| Hub operations | Shipment receiving, dispatch, and agent assignment. |
| Delivery | Agent workflow, OTP verification, and failed attempts. |
| Assignment | Manual, automatic, emergency, and retry assignment paths. |
| Tracking | Tracking number lookup and tracking history. |
| Payments | Online payment and payment verification/refund operations. |
| COD | Cash collection and settlement. |
| Invoice | Invoice snapshot, numbering, and retrieval. |
| Rating | Customer rating and administrative rating views. |
| Audit | Operational audit records. |
| Search | Paginated customer and administrative shipment search. |
| Analytics | Dashboard and operational/payment reports. |
| Export | CSV downloads for supported reports. |
| Notifications | In-app notification records and customer notification APIs. |

---
## 🔐 Authentication and Authorization
The application supports local authentication and Google OAuth 2.0 login.
### Local Authentication
The local authentication controller is mapped under `/auth`. Registration is exposed through `POST /auth/register`. Login is exposed through `POST /auth/login`. Successful authentication returns an authentication response DTO. The JWT authentication filter processes bearer tokens on protected requests. Password encoding is configured with BCrypt.
### JWT Authentication
JWT configuration is read from application properties and environment variables. The secret is provided through `JWT_SECRET`. The configured access-token expiration is `86400000` milliseconds. The configured refresh-token expiration is `604800000` milliseconds. These values correspond to 24 hours and 7 days respectively. The API client should send the access token in the standard Authorization header.
```http
Authorization: Bearer <access-token>
```
Do not commit real JWT secrets to Git. Use a sufficiently strong secret for each deployed environment.
### Google OAuth 2.0
Google OAuth2 client registration is configured through Spring Security. The client ID is read from `GOOGLE_CLIENT_ID`. The client secret is read from `GOOGLE_CLIENT_SECRET`. The configured scopes are `openid`, `profile`, and `email`. The OAuth2 success handler processes successful Google authentication. A valid Google Cloud OAuth client and authorized redirect URI are required. The redirect URI must match the value configured in the Google Cloud Console and the deployed application.
### Authentication Endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/register` | Register a local user. |
| POST | `/auth/login` | Authenticate a local user. |
| GET | `/oauth2/authorization/google` | Start Google OAuth2 login through Spring Security. |
The Google authorization endpoint is provided by Spring Security OAuth2 Client.
### Authentication Notes
- Public authentication routes are permitted without an existing bearer token.
- Protected API requests require authentication.
- Invalid or missing credentials should not be treated as an authenticated user.
- Role-specific operations are guarded by URL rules and method-level annotations.
- The backend should not rely on frontend route hiding as an authorization mechanism.

---
## 👥 User Roles
The platform defines the following application roles.
| Role | Responsibility |
|---|---|
| `CUSTOMER` | Creates and manages own shipments, tracks parcels, pays, and rates delivered shipments. |
| `ADMIN` | Manages platform operations, hubs, pricing, assignments, reports, and administrative workflows. |
| `HUB_OPERATOR` | Performs operations for the hub to which the operator is assigned. |
| `DELIVERY_AGENT` | Handles assigned shipments, delivery progress, OTP verification, failed delivery, and COD collection. |
### Role Separation
A customer must not access another customer's private shipment data. A hub operator must operate within the assigned hub's ownership boundary. A delivery agent must act on shipments assigned to that agent. An administrator has privileged operational access. The application uses both URL-level access rules and method-level authorization where configured.
### Role Naming
The security configuration uses Spring Security role conventions. For example, `hasRole('ADMIN')` checks for the authority `ROLE_ADMIN`. Clients should not send role values as proof of authorization. The backend derives authenticated identity and authorities from the security context.

---
## 👤 User Management
User identity is represented by the `User` entity. The user repository provides persistence operations for user records. The authentication service handles local registration and login. The custom user details service integrates application users with Spring Security. User DTOs are used for registration, authentication, and user responses.
### User-Related Concepts
- User identifier.
- Email or login identity.
- Encoded password for local accounts.
- Assigned role.
- Authentication provider information.
- Hub association for relevant staff users.
- Delivery-agent association for operational assignment.
### User Security Rules
- Passwords must never be stored in plain text.
- Sensitive user fields should not be returned in public DTOs.
- Administrative role changes must be restricted to authorized staff workflows.
- A customer-facing endpoint must use the authenticated principal for ownership checks.
- Do not accept a customer ID from the request body as the sole ownership proof.

---
## 📦 Shipment Management
The shipment module is the central business domain of the application. A shipment stores sender and receiver information, package information, pricing information, operational state, tracking identity, and payment/COD details where applicable.
### Customer Shipment Capabilities
- Create a shipment.
- Retrieve a shipment by identifier.
- Retrieve shipment details by tracking number.
- Update supported shipment information.
- Cancel an eligible shipment.
- Request a price estimate.
- Retrieve tracking history.
- Retrieve the authenticated customer's paginated shipment list.
- Filter the customer's shipment list by status.
- Retrieve invoice information associated with a shipment.
- Submit a rating after successful delivery.
- Choose a delivery priority: `STANDARD`, `EXPRESS`, or `URGENT`.
### Shipment Creation
The customer submits sender, receiver, package, and shipment-related details. The backend validates the request. The backend calculates the price through the pricing service. The shipment service persists the shipment. A tracking number is associated with the shipment for subsequent tracking operations. An invoice snapshot can be generated through the invoice workflow. The shipment-created notification record is created through the in-app notification service where the event integration is invoked.
### Shipment Ownership
A customer may access only their own shipment records through customer operations. Administrative access is handled through protected administrative routes. A public tracking lookup is separate from customer-private shipment retrieval. The service layer is responsible for enforcing ownership.
### Shipment Updates
Updates are restricted to supported shipment fields and lifecycle rules. A client should not directly overwrite protected fields such as calculated pricing, internal assignment information, or trusted lifecycle metadata. The service layer validates whether the requested update is permitted for the shipment's current state.
### Shipment Cancellation
Cancellation is performed through the shipment cancellation operation. The backend validates whether the shipment is eligible for cancellation. A cancelled shipment must not continue through the normal delivery lifecycle. Payment and refund handling must follow the applicable payment workflow.

---
## 🔄 Shipment Lifecycle
The shipment lifecycle represents the operational progress of a parcel. The current domain includes the following principal states.
```text
CREATED
   |
   v
CONFIRMED
   |
   v
PICKED_UP
   |
   v
IN_TRANSIT
   |
   v
OUT_FOR_DELIVERY
   |
   v
DELIVERED
```
Exceptional states include:
```text
CANCELLED
FAILED_DELIVERY
RETURNED
```
### Lifecycle State Descriptions
| Status | Meaning |
|---|---|
| `CREATED` | Shipment record has been created. |
| `CONFIRMED` | Shipment has passed the applicable confirmation step. |
| `PICKED_UP` | Shipment has been picked up for movement. |
| `IN_TRANSIT` | Shipment is moving through the logistics network. |
| `OUT_FOR_DELIVERY` | Shipment is with the delivery agent for final delivery. |
| `DELIVERED` | Delivery has been successfully completed. |
| `CANCELLED` | Shipment has been cancelled through an allowed workflow. |
| `FAILED_DELIVERY` | A delivery attempt has failed. |
| `RETURNED` | Shipment has entered or completed the return workflow. |
| `PICKUP_FROM_HUB` | After a failed delivery, the parcel is held for collection from the hub. |
### State Transition Rules
Shipment transitions are handled through service-level business logic. The application should reject invalid transitions. The delivery agent workflow exposes specific actions rather than permitting arbitrary status assignment. The hub operator workflow handles receiving and dispatch operations. The administrator has a separate privileged assignment and emergency workflow.
### Terminal and Exceptional States
`DELIVERED` represents successful completion of the delivery process. `CANCELLED` represents a cancelled shipment. `RETURNED` represents a return path. `FAILED_DELIVERY` records an unsuccessful delivery outcome and may be followed by a controlled retry or return decision depending on the workflow. A terminal or exceptional state must not be treated as an ordinary active shipment state.
### Status History
Status changes are reflected in shipment tracking history. The tracking history records the shipment's progression and associated operational details. Use the tracking history endpoint to inspect the recorded timeline.

---
## 💰 Server-Side Pricing Engine
Shipment pricing is calculated by backend services. The client may request an estimate, but the backend remains authoritative for the calculated amount.
### Pricing Components
The pricing module uses a configurable pricing model. Pricing configuration is persisted through the pricing configuration repository. The active pricing configuration is exposed through the administrative pricing API. The price estimate request is represented by `PriceEstimateRequestDto`. The response is represented by `PriceEstimateResponseDto`.
### Pricing Responsibilities
- Validate the shipment details required for an estimate.
- Read the active pricing configuration.
- Apply the configured pricing rules.
- Apply supported shipment priority rules.
- Return a server-calculated estimate.
- Use backend-calculated pricing during shipment creation.
### Pricing Configuration
Administrators can create pricing configuration through the protected pricing API. The active configuration can be retrieved through the active pricing endpoint. The pricing configuration request and response use dedicated DTOs.
### Pricing API
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/admin/pricing` | ADMIN | Create or update pricing configuration according to service rules. |
| GET | `/api/admin/pricing/active` | ADMIN | Retrieve the active pricing configuration. |
| POST | `/api/shipments/estimate` | Authenticated | Calculate an estimate for shipment details. |
### Pricing Integrity
Never trust a total amount supplied by the browser. Never use a client-provided price as the source of truth for invoice or payment amount. Recalculate or retrieve the trusted backend amount before creating a payment order. Store the pricing snapshot required for the shipment's commercial record.

---
## 🏢 Hub Management
Hubs represent operational locations in the logistics network. The hub entity stores the hub's operational identity and relationships. Administrators manage hubs through `/api/admin/hubs`.
### Admin Hub Capabilities
- Create a hub.
- List hubs.
- Retrieve a hub by identifier.
- Update hub information.
- Deactivate a hub.
- Assign a hub operator.
- Associate a delivery agent with a hub.
### Hub API
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/admin/hubs` | ADMIN | Create a hub. |
| GET | `/api/admin/hubs` | ADMIN | List hubs. |
| GET | `/api/admin/hubs/{hubId}` | ADMIN | Retrieve one hub. |
| PUT | `/api/admin/hubs/{hubId}` | ADMIN | Update hub details. |
| PATCH | `/api/admin/hubs/{hubId}/deactivate` | ADMIN | Deactivate a hub. |
| PATCH | `/api/admin/hubs/{hubId}/operators/{userId}` | ADMIN | Associate an operator with a hub. |
| PATCH | `/api/admin/hubs/{hubId}/agents/{userId}` | ADMIN | Associate an agent with a hub. |
### Hub Ownership
A hub operator is associated with a hub. Hub-level operations must validate the operator's assigned hub. A hub operator should not be able to manipulate shipments belonging to an unrelated hub. The service layer is responsible for applying this ownership rule.
### Hub Operations
Hub operators can receive shipments and dispatch shipments. They can assign or reassign shipments to delivery agents according to the implemented workflow. They can retry assignment after a failed delivery workflow. They can mark a shipment for pickup from the hub where the workflow requires it. They can enable or disable automatic assignment through the hub operation endpoint.

---
## 🧑‍💼 Hub Operator Operations
Hub operator endpoints are grouped under `/api/hub`. The security configuration permits the hub operator role and administrator role at the URL level. Individual methods apply additional role restrictions where configured.
### Hub Operator API
| Method | Endpoint | Purpose |
|---|---|---|
| PATCH | `/api/hub/shipments/{shipmentId}/assign?deliveryAgentId={id}` | Assign a shipment to an agent. |
| PATCH | `/api/hub/shipments/{shipmentId}/reassign?deliveryAgentId={id}` | Reassign a shipment. |
| PATCH | `/api/hub/shipments/{shipmentId}/retry?deliveryAgentId={id}` | Retry an eligible assignment. |
| PATCH | `/api/hub/shipments/{shipmentId}/pickup-from-hub` | Mark the pickup-from-hub decision. |
| PATCH | `/api/hub/automatic-assignment` | Toggle automatic assignment. |
| PATCH | `/api/hub/shipments/{shipmentId}/receive` | Mark a shipment as received at the hub. |
| PATCH | `/api/hub/shipments/{shipmentId}/dispatch` | Dispatch a shipment from the hub. |
### Automatic Assignment Toggle
The request uses `AutomaticAssignmentToggleRequestDto`. The request contains the enabled state. The service applies the change to the authenticated hub operator's operational context. The endpoint returns a no-content response when the operation succeeds.
### Hub Operator Workflow Example
1. Authenticate as a hub operator.
2. Retrieve operational shipment information through the applicable workflow.
3. Confirm that the shipment belongs to the operator's hub.
4. Mark the shipment as received when it reaches the hub.
5. Assign or reassign a delivery agent when required.
6. Dispatch the shipment when it is ready to leave the hub.
7. Use retry or pickup-from-hub operations only when the business rules allow them.

---
## 🚚 Assignment and Workload Balancing
Shipment assignment determines which delivery agent is responsible for a delivery task. Assignment data is separate from the shipment's primary status. The platform supports administrative assignment, hub operator assignment, reassignment, retry, and automatic assignment.
### Assignment Capabilities
- Assign a shipment to a delivery agent.
- Reassign an eligible shipment.
- Record assignment history.
- Track assignment actions.
- Retry assignment after a failed delivery attempt.
- Use automatic assignment logic.
- Allow administrator emergency assignment.
- Associate agents with hubs.
### Assignment History
The `AssignmentHistory` entity stores assignment-related history. Assignment actions are represented by the `AssignmentAction` enum. The history service and repository provide the persistence and retrieval layer for assignment records.
### Automatic Assignment
Automatic assignment is implemented through the automatic assignment service. The workflow selects an eligible delivery agent based on the service's operational selection rules. The design supports workload-aware assignment. The hub operator can control the automatic-assignment setting through the dedicated endpoint.
### Admin Assignment APIs
| Method | Endpoint | Purpose |
|---|---|---|
| PATCH | `/api/admin/shipments/{shipmentId}/assign` | Perform an administrative assignment. |
| PATCH | `/api/admin/shipments/{shipmentId}/emergency-assign` | Perform an emergency assignment. |
### Assignment Validation
The backend validates the shipment and agent relationship. The backend checks whether the requested operation is allowed for the shipment's current workflow state. The hub boundary is enforced for hub-operator operations. The authenticated role is checked before the operation is executed.
### Assignment State Separation
Shipment status answers: where is the parcel in its lifecycle? Assignment status answers: what is the state of the delivery-agent assignment? These concepts should not be collapsed into one field. Keeping them separate allows the system to represent an in-transit shipment with an assignment that has been accepted, rejected, or reassigned.

---
## 🚛 Delivery Agent Workflow
Delivery-agent endpoints are grouped under `/api/delivery`. The controller is protected for the `DELIVERY_AGENT` role.
### Delivery Agent Capabilities
- View assigned shipments.
- Accept an assignment.
- Reject an assignment.
- Mark a shipment as picked up.
- Mark a shipment in transit.
- Mark a shipment out for delivery.
- Complete delivery after OTP verification.
- Record a failed delivery attempt.
- View performance statistics.
- View assigned COD shipments.
- Record COD collection.
### Delivery Agent API
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/delivery/shipments` | List assigned shipments. |
| PATCH | `/api/delivery/shipments/{shipmentId}/accept` | Accept assignment. |
| PATCH | `/api/delivery/shipments/{shipmentId}/reject` | Reject assignment. |
| PATCH | `/api/delivery/shipments/{shipmentId}/pickup` | Mark pickup. |
| PATCH | `/api/delivery/shipments/{shipmentId}/in-transit` | Mark in transit. |
| PATCH | `/api/delivery/shipments/{shipmentId}/out-for-delivery` | Mark out for delivery. |
| PATCH | `/api/delivery/shipments/{shipmentId}/deliver` | Complete delivery after OTP validation. |
| PATCH | `/api/delivery/shipments/{shipmentId}/failed-delivery` | Record a failed delivery. |
| GET | `/api/delivery/statistics` | Retrieve current agent performance statistics. |
| GET | `/api/delivery/shipments/cod` | List assigned COD shipments. |
| PATCH | `/api/delivery/shipments/{shipmentId}/cod-collection` | Record COD collection. |
### Assignment Acceptance
The agent must act on an assignment addressed to that agent. The service validates the assignment before accepting it. The accept endpoint does not replace the full shipment lifecycle. The agent can reject an assignment through the dedicated rejection endpoint.
### Delivery Progress
The agent uses explicit operations to progress a shipment. The service validates the requested transition. A client should not call a generic update endpoint to bypass delivery workflow rules.
### Delivery Completion
The delivery endpoint accepts a `DeliveryOtpVerificationRequestDto` request. The submitted OTP is passed to the delivery-agent service. The service verifies the OTP before completing the delivery operation. A successful delivery endpoint returns a no-content response.
### Agent Performance
The statistics endpoint returns an `AgentPerformanceStatsDto`. The service calculates performance for the currently authenticated agent. Do not use another agent's identifier as a substitute for the authenticated principal.

---
## 🔐 OTP-Based Delivery Verification
The delivery completion endpoint requires OTP verification. The delivery agent submits the OTP through the delivery endpoint. The backend validates the OTP through the delivery OTP service. Only a valid OTP should allow the shipment to be marked delivered.
### OTP Verification API
```http
PATCH /api/delivery/shipments/{shipmentId}/deliver
Content-Type: application/json
Authorization: Bearer <delivery-agent-token>
```
The request body is represented by `DeliveryOtpVerificationRequestDto`. The exact JSON field names should be taken from that DTO in the source code when building a Postman request.
### OTP Integration Note
The current project includes a delivery OTP service abstraction and notification-related implementation. The current source includes a mock OTP notification implementation that logs a test OTP in its configured profile. That logging implementation is a development/testing mechanism, not a production SMS provider. Do not expose OTP values in production logs. A real SMS provider should be integrated before production use of OTP delivery.

---
## 🧪 Failed Delivery Handling
Failed delivery is represented as an explicit operational outcome. The delivery agent records a failed attempt through the dedicated endpoint. The request is represented by `FailedDeliveryRequestDto`. The failed-delivery reason is represented by the `FailedDeliveryReason` enum. The delivery-attempt model stores attempt-related information.
### Failed Delivery Capabilities
- Record an unsuccessful attempt.
- Capture the reason supplied through the request.
- Preserve delivery-attempt history.
- Update the shipment workflow according to service rules.
- Support retry assignment through hub operations.
- Support pickup-from-hub handling where applicable.
### Failed Delivery API
```http
PATCH /api/delivery/shipments/{shipmentId}/failed-delivery
```
The request body must follow `FailedDeliveryRequestDto`. The service validates that the agent is allowed to update the shipment. The service records the failed attempt.
### Retry API
```http
PATCH /api/hub/shipments/{shipmentId}/retry?deliveryAgentId={id}
```
The retry operation is restricted to the hub operator role in the controller method. The service validates that retry is allowed for the shipment.
### Pickup From Hub API
```http
PATCH /api/hub/shipments/{shipmentId}/pickup-from-hub
```
This operation records the pickup-from-hub decision for an eligible shipment.
### Failed Delivery Rules
- Do not mark a shipment delivered after an unsuccessful attempt.
- Preserve each delivery attempt as a separate operational record.
- Validate the authenticated agent's assignment.
- Use the hub retry workflow for reassignment.
- Keep the failure reason available for operational review.

---
## 📍 Shipment Tracking
Each shipment has a tracking identifier used for shipment lookup. The public tracking lookup is separate from private customer shipment retrieval. The tracking service returns a tracking response DTO. Tracking history is represented through tracking history DTOs.
### Tracking APIs
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/shipments/tracking/{trackingNumber}` | Retrieve tracking information by tracking number. |
| GET | `/api/shipments/tracking/{trackingNumber}/history` | Retrieve tracking history. |
### Tracking Information
The tracking response may include shipment tracking identity and current shipment status. Tracking history represents the recorded progression of the shipment. The exact response fields are defined by `ShipmentTrackingResponseDto` and `TrackingHistoryDto`.
### Tracking Privacy
Only expose information intended for tracking users. Do not return private customer account data or internal staff information through public tracking responses. Use the dedicated authenticated shipment retrieval endpoint for customer-private details.

---
## 💳 Payments and COD
The platform supports online payment workflows and Cash on Delivery. Payment records are represented by the `OnlinePayment` entity. Payment state is represented by payment-related enums. COD collection and settlement are modeled separately from online payment transactions.
### Online Payment Integration
Razorpay is used for the online payment integration. The Razorpay Java SDK dependency is included in the Maven project. The backend creates payment orders through the online payment service. The backend verifies payment details through a dedicated verification operation. A webhook endpoint is exposed for Razorpay events. The webhook route is permitted at the security URL layer because signature validation is handled in the webhook workflow.
### Online Payment APIs
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/customer/payments/shipments/{shipmentId}/order` | Create an online payment order for a shipment. |
| POST | `/api/customer/payments/verify` | Verify an online payment. |
| GET | `/api/customer/payments/my` | Retrieve the authenticated customer's payments. |
| POST | `/api/admin/payments/{paymentId}/refund` | Initiate an administrative refund operation. |
| POST | `/api/webhooks/razorpay` | Receive Razorpay webhook events. |
### Payment Configuration
The following environment variables are used by the application:
- `RAZORPAY_KEY_ID`
- `RAZORPAY_KEY_SECRET`
- `RAZORPAY_WEBHOOK_SECRET`
The values are optional in the checked-in properties file but must be configured for the corresponding payment functionality. Never commit production payment secrets.
### Payment Verification Principles
- Create payment orders on the backend.
- Use the trusted shipment amount.
- Verify payment signatures on the backend.
- Do not trust a client success screen as proof of payment.
- Process webhook signatures using the configured webhook secret.
- Keep payment status separate from shipment status.
- Handle refunds through the administrative payment workflow.
### Payment Status Concepts
The payment domain defines payment status and refund status enums. The exact values are represented by `PaymentStatus` and `RefundStatus`. The application should use these enums consistently rather than introducing ad-hoc strings.

---
## 💵 Cash on Delivery (COD)
COD allows the customer to pay the delivery amount in cash at the time of delivery. COD collection is handled by the assigned delivery agent. COD settlement is handled through administrative settlement operations.
### COD Collection
The agent can retrieve assigned COD shipments. The agent can submit a COD collection request for a shipment. The request and response use `CodCollectionRequestDto` and `CodCollectionResponseDto`. The collection status is represented by `CodCollectionStatus`.
### COD APIs
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/delivery/shipments/cod` | List COD shipments assigned to the current agent. |
| PATCH | `/api/delivery/shipments/{shipmentId}/cod-collection` | Record collected COD amount/details. |
| GET | `/api/admin/cod-settlements/pending` | Retrieve pending COD settlements. |
| PATCH | `/api/admin/cod-settlements/{shipmentId}/settle` | Settle COD for a shipment. |
| GET | `/api/admin/cod-settlements/report` | Retrieve COD settlement report. |
### COD Settlement
The administrator can inspect pending settlement records. The administrator can settle an eligible shipment's COD amount. The settlement status is represented by `CodSettlementStatus`. The report includes summary information and shipment-level settlement data through the report DTOs.
### COD Financial Separation
COD collection and COD settlement are different events. Collection records the amount received from the customer. Settlement records the amount handed over or reconciled through the administrative process. The system tracks collection and settlement states separately. This separation supports pending settlement reporting.
### COD Business Rules
- Only the assigned delivery agent should collect COD for the shipment.
- The collection request must be validated.
- The amount must be checked against the expected COD amount according to service rules.
- Settlement is an administrative operation.
- A settled COD record must not be treated as pending.
- Reports should distinguish collected, settled, and pending amounts.

---
## 🧾 Invoice Management
The invoice module provides invoice data associated with shipments. The `Invoice` entity represents persisted invoice information. Invoice number generation is handled by the invoice number service. Invoice snapshot handling is separated into the invoice snapshot service. Invoice creation and retrieval are implemented through dedicated services.
### Invoice Capabilities
- Generate an invoice record for a shipment through the invoice workflow.
- Maintain invoice numbering.
- Store an invoice snapshot.
- Retrieve an invoice by invoice identifier.
- Retrieve an invoice by shipment identifier.
- Retrieve an invoice by invoice number.
- Generate the invoice automatically when a shipment is confirmed.
- Assign sequential invoice numbers.
### Invoice APIs
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/invoices/{invoiceId}` | Retrieve invoice by invoice ID. |
| GET | `/api/invoices/shipment/{shipmentId}` | Retrieve invoice associated with a shipment. |
| GET | `/api/invoices/number/{invoiceNumber}` | Retrieve invoice by invoice number. |
### Invoice Data
Invoice information is based on the invoice entity and snapshot service. The snapshot is intended to preserve the relevant commercial details for the invoice record. Use the invoice DTO/entity implementation as the source of truth for exact persisted field names.
### Invoice Output Note
The current controller exposes invoice retrieval endpoints. The current controller does not expose a PDF download endpoint. Do not describe PDF invoice rendering or PDF download as implemented unless that functionality is added separately.

---
## ⭐ Ratings and Feedback
Customers can submit feedback for eligible delivered shipments. The rating entity is persisted in the `ratings` collection. The rating request and response are represented by `RatingRequestDto` and `RatingResponseDto`.
### Rating Rules
- The customer must own the shipment.
- The shipment must be delivered.
- A shipment can receive only one rating.
- The rating uses a star value and optional feedback according to the request DTO.
- Duplicate rating attempts are rejected by the business/persistence rules.
### Customer Rating APIs
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/customer/ratings/{shipmentId}` | Submit a rating for an eligible shipment. |
| GET | `/api/customer/ratings/my` | Retrieve the current customer's ratings. |
| GET | `/api/customer/ratings/shipment/{shipmentId}` | Retrieve rating information for a shipment subject to access rules. |
### Admin Rating APIs
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/admin/ratings` | Retrieve administrative rating data. |
| GET | `/api/admin/ratings/statistics` | Retrieve rating statistics. |
### Rating Validation
The service checks the authenticated customer identity. The service validates shipment ownership. The service validates delivered status. The persistence layer protects against duplicate shipment ratings. The API should return a meaningful error when a rating is not allowed.

---
## 🧾 Audit Logs
The audit module records important operational actions. The `AuditLog` entity represents audit log records. The audit action and entity type are represented by enums. The repository and service provide persistence and operational integration.
### Audit Log Concepts
- Actor or user responsible for the action.
- Action type.
- Entity type.
- Related entity identifier.
- Timestamp.
- Relevant context captured by the service.
The exact stored field names are defined by the `AuditLog` entity.
### Audit Coverage
The audit service is integrated with operational workflows in the current source. Assignment history and shipment tracking history provide additional domain-specific timelines. Audit logs are not a replacement for shipment tracking history. Audit logs describe system actions; tracking history describes shipment progress.
Audit entries are recorded from the shipment, administrative assignment, hub operator, delivery agent, and automatic assignment services.
### Audit Design Rules
- Record important privileged actions.
- Preserve actor identity where available.
- Keep timestamps consistent.
- Avoid storing secrets or credentials in audit metadata.
- Do not allow ordinary customers to alter audit records.
- Use audit history to support operational review and troubleshooting.

---
## 🔎 Search, Filtering, and Pagination
The shipment search module supports paginated customer and administrative search. The customer endpoint returns the authenticated customer's shipments. The administrative endpoint supports a set of operational filters.
### Customer Search
```http
GET /api/shipments/my?page=0&size=10
```
An optional `status` query parameter filters the current customer's shipments by `ShipmentStatus`. The default page is `0`. The default page size is `10`. The response uses `PageResponse<ShipmentSummaryDto>`.
### Admin Search
```http
GET /api/admin/shipments?page=0&size=10
```
Supported optional filters include:
- `status`
- `fromDate`
- `toDate`
- `customerId`
- `agentId`
- `hubId`
- `priority`
- `trackingNumber`
Date filters use ISO date values. The response uses `PageResponse<ShipmentSummaryDto>`.
### Search API Summary
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/api/shipments/my` | Authenticated customer context | Paginated current-customer shipment list. |
| GET | `/api/admin/shipments` | ADMIN | Paginated multi-filter shipment search. |
### Pagination Notes
Page numbering starts at zero. The default page size is ten records. Clients should not request excessively large page sizes. Use the page metadata returned by the response to determine whether another page exists.
### Query Optimization
- Filtering and pagination run inside MongoDB.
- Compound indexes support the customer, status, agent, hub, priority, and date queries.
- A unique index is defined on the tracking number.
- Search queries fetch only the fields needed for the shipment summary.
- The maximum page size is 100.
### Search Integrity
Customer search derives the user identity from the authenticated principal. Administrative search is protected by the admin role. Filter values are parsed into the corresponding enum or date types. The backend should validate date ranges and paging inputs before querying the database.

---
## 📈 Analytics and Reports
Administrative analytics provide a high-level view of platform activity. The current backend includes dashboard analytics, shipment analytics, revenue/payment analytics, date-wise trends, COD settlement reports, and CSV report export.
### Dashboard Analytics
The dashboard analytics service returns summary counts. The DTO includes total shipments, delivered shipments, pending shipments, failed shipments, total customers, and total delivery agents.
### Dashboard API
```http
GET /api/admin/dashboard/analytics
```
The endpoint is restricted to administrators through the `/api/admin/**` security rule.
### Shipment Analytics
The shipment analytics service returns shipment totals and status-based metrics. The report includes delivered, active, failed, cancelled, and returned shipment metrics. It also includes delivery success, failure, and cancellation rates. A status distribution is included in the analytics DTO.
### Shipment Analytics API
```http
GET /api/admin/shipments/analytics
```
### Revenue and Payment Analytics
The revenue/payment analytics service summarizes online payment activity and COD activity. The response includes transaction counts, paid/pending/failed/refunded payment counts, refund totals, gross and net online revenue, and COD collection metrics. The response is represented by `RevenuePaymentAnalyticsDto`.
### Revenue and Payment API
```http
GET /api/admin/payments/analytics
```
### Date-Wise Trends
The date-wise trends service provides daily analytics over a requested date range. The response includes the selected start and end dates. It includes shipment creation counts, successful online payment counts, revenue values, refunds, net online revenue, and COD collection values. Daily trend records are represented by `DailyTrendDto`. The overall response is represented by `DateWiseTrendsDto`.
### Date-Wise Trends API
```http
GET /api/admin/analytics/date-wise-trends?startDate=2026-01-01&endDate=2026-01-31
```
The date parameters are optional in the controller. The service applies the date validation and range behavior. Use ISO date format: `YYYY-MM-DD`.
### COD Settlement Report
The COD settlement report summarizes collected and settled COD records. It includes pending settlement counts and amounts. The report can be filtered by date range and delivery agent through its controller parameters.
### COD Settlement Report API
```http
GET /api/admin/cod-settlements/report
```
Optional query parameters include `fromDate`, `toDate`, and `deliveryAgentId`.
### CSV Report Export
The report export controller returns CSV data as a downloadable attachment. The response includes a UTF-8 byte-order mark to improve compatibility with spreadsheet applications. The content type is `text/csv;charset=UTF-8`.
### Supported CSV Reports
| Report path value | Exported content |
|---|---|
| `dashboard` | Dashboard summary metrics. |
| `shipments` | Shipment metrics and status distribution. |
| `payments` | Online payment and COD metrics. |
| `date-wise-trends` | Date range summary and daily trend rows. |
| `cod-settlements` | COD settlement summary and shipment-level rows. |
### Report Export API
```http
GET /api/admin/reports/{report}/export
```
Optional query parameters:
- `startDate`
- `endDate`
- `deliveryAgentId`
Example:
```http
GET /api/admin/reports/date-wise-trends/export?startDate=2026-01-01&endDate=2026-01-31
```
Example COD export:
```http
GET /api/admin/reports/cod-settlements/export?startDate=2026-01-01&endDate=2026-01-31&deliveryAgentId=AGENT_ID
```
### Export Behavior
The export service reuses existing analytics and report services. This keeps CSV report values aligned with the corresponding JSON analytics. Unknown report names are rejected with a bad-request error. The controller sets a download filename containing the report name and current date.
### Analytics Security
All administrative analytics and report export endpoints are protected under `/api/admin/**`. A user without administrator authorization should receive a forbidden response.

---
## 🔔 Notification System
The project includes an in-app notification foundation. Notification records are persisted through the `Notification` entity and `NotificationRepository`. The customer notification controller exposes APIs to view and manage a customer's notifications. Shipment-related notification events are orchestrated through `ShipmentNotificationService`.
### Implemented In-App Notification Features
- Persist a notification for a recipient.
- Store a title and message.
- Store a notification type.
- Associate a notification with a shipment where applicable.
- Store a related tracking number where applicable.
- Retrieve all notifications for the authenticated customer.
- Retrieve unread notifications.
- Retrieve unread notification count.
- Mark one notification as read.
- Mark all notifications as read.
### Customer Notification APIs
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/customer/notifications` | Retrieve the current customer's notifications. |
| GET | `/api/customer/notifications/unread` | Retrieve unread notifications. |
| GET | `/api/customer/notifications/unread-count` | Retrieve unread count. |
| PATCH | `/api/customer/notifications/{notificationId}/read` | Mark one notification as read. |
| PATCH | `/api/customer/notifications/read-all` | Mark all notifications as read. |
### Notification Event Service
The current shipment notification service contains methods for:
- Shipment created.
- Shipment status updated.
- Delivery agent assigned.
- Delivery agent reassigned.
- Delivery failed.
- Delivery OTP required.
The notification type is represented by `NotificationType`.
Payment and refund notification types are defined, but their events are not yet connected.
### Notification Record Fields
The current notification entity contains:
- Recipient ID.
- Title.
- Message.
- Notification type.
- Related shipment ID.
- Related tracking number.
- Read flag.
- Creation timestamp.
- Read timestamp.
### Remaining Notification Integration
Real external notification delivery is not complete. The remaining integration work is to connect and configure a real provider for the required delivery channels. Potential channels include email, SMS, and push notifications. The exact provider should be selected and configured separately for development and production.
### Production Notification Checklist
- Select an email provider.
- Configure sender identity and verified domain where required.
- Select an SMS provider.
- Configure sender ID or approved template requirements where applicable.
- Store API credentials as environment secrets.
- Implement provider adapters behind a notification interface.
- Handle provider timeouts and failures.
- Add retry and backoff behavior.
- Avoid sending duplicate messages for the same event.
- Log delivery metadata without logging secrets or OTP values.
- Add integration tests using a provider sandbox or mock server.
- Configure delivery status monitoring.
### Important Notification Distinction
In-app notification persistence and customer notification APIs are implemented. Real email/SMS/push delivery is the remaining notification integration. The current mock OTP notification logger is for development/testing and is not a production SMS gateway.

---
## 🛡️ Security Architecture
Security is enforced through Spring Security, JWT authentication, OAuth2 login, and method-level authorization.
### URL-Level Access Rules
| URL pattern | Access rule |
|---|---|
| `/auth/**` | Public. |
| `/oauth2/**` | Public authentication initiation. |
| `/login/**` | Public authentication callback flow. |
| `/razorpay-test.html` | Public test page. |
| `POST /api/webhooks/razorpay` | Public at URL layer; webhook signature must be validated. |
| `/api/admin/**` | ADMIN. |
| `/api/hub/**` | HUB_OPERATOR or ADMIN. |
| `/api/delivery/**` | DELIVERY_AGENT or ADMIN. |
| `/api/customer/**` | CUSTOMER or ADMIN. |
| Other routes | Authentication required. |
### Method-Level Authorization
The project enables method security. Controllers use `@PreAuthorize` where additional role restrictions are required. Method-level authorization provides a second layer of protection for sensitive operations.
### 401 and 403 Responses
API authentication failures are configured to return JSON responses. A missing or invalid authentication context results in an HTTP 401 response for protected API requests. An authenticated user without the required role receives HTTP 403. Example unauthorized response:
```json
{
  "status": 401,
  "error": "Unauthorized",
  "message": "Authentication is required"
}
```
Example forbidden response:
```json
{
  "status": 403,
  "error": "Forbidden",
  "message": "You do not have permission to access this resource"
}
```
### Security Practices
- Keep JWT secrets out of source control.
- Keep OAuth client secrets out of source control.
- Keep Razorpay secrets out of source control.
- Use HTTPS in deployed environments.
- Validate Razorpay webhook signatures.
- Use BCrypt for local password encoding.
- Derive the current user from the security context.
- Enforce resource ownership in service methods.
- Enforce hub ownership for hub-level operations.
- Avoid returning internal identifiers or private user details unnecessarily.
- Do not log passwords, tokens, payment secrets, or OTP values.

---
## 🧪 Validation and Error Handling
The application uses Jakarta Bean Validation and centralized exception handling. Request DTOs define validation constraints for supported input fields. The global exception handler maps application exceptions into API error responses.
### Validation Areas
- Authentication request fields.
- Shipment creation and update fields.
- Address information.
- Package details.
- Pricing request fields.
- Payment verification fields.
- COD collection details.
- Delivery OTP request.
- Failed delivery request.
- Rating request.
- Hub creation and update fields.
- Automatic assignment toggle request.
### Error Handling Principles
- Return a suitable HTTP status code.
- Return a readable error message.
- Do not expose stack traces to API clients.
- Do not expose database credentials or secrets.
- Keep validation errors understandable.
- Use not-found responses for missing resources.
- Use unauthorized responses for missing authentication.
- Use forbidden responses for insufficient privileges.
- Use bad-request responses for invalid business requests.
### Common HTTP Status Codes
| Status | Meaning |
|---|---|
| 200 | Request completed successfully. |
| 201 | Resource created successfully. |
| 204 | Request completed with no response body. |
| 400 | Invalid request or business rule violation. |
| 401 | Authentication is required or invalid. |
| 403 | Authenticated user lacks permission. |
| 404 | Requested resource was not found. |
| 409 | Conflict such as a duplicate or incompatible state. |
| 500 | Unexpected server-side failure. |

---
## 🗂️ Data Model Overview
The following table lists the main persistence entities found in the current project source.
| Entity | Purpose |
|---|---|
| `User` | User identity and role information. |
| `Shipment` | Shipment details and lifecycle information. |
| `Address` | Sender/receiver address information. |
| `PackageDetails` | Package dimensions or package-related information. |
| `Hub` | Operational hub information. |
| `DeliveryAttempt` | Delivery attempt history. |
| `AssignmentHistory` | Shipment assignment history. |
| `TrackingHistory` | Shipment tracking events. |
| `OnlinePayment` | Online payment transaction data. |
| `Invoice` | Invoice snapshot and invoice identity. |
| `InvoiceSequence` | Invoice numbering support. |
| `Rating` | Customer rating and feedback. |
| `Notification` | In-app notification records. |
| `AuditLog` | Operational audit records. |
| `PricingConfig` | Pricing configuration. |
### Shipment-Related Enums
The current source defines enums for shipment status, shipment type, priority, and related assignment concepts.
### Payment-Related Enums
The current source defines payment method, payment status, refund status, COD collection status, COD settlement status, and payment payer concepts.
### Security-Related Enums
The current source defines role and authentication provider enums.
### Audit-Related Enums
The current source defines audit action and audit entity type enums.
### Notification-Related Enums
Notification types are represented through `NotificationType`.
### Persistence Notes
MongoDB is the primary persistence layer. The configured local database name is `logistics_platform`. MongoDB auto-index creation is enabled in the current application properties. Use the entity and repository source as the authoritative reference for exact field names and index definitions.

---
## 📡 API Reference
This section summarizes the REST routes exposed by the controllers in the current project source. All examples assume the backend is running locally on port `8081`.
```text
http://localhost:8081
```
Unless stated otherwise, protected endpoints require a bearer token. The endpoint tables describe route mappings; request and response fields are defined by the corresponding DTOs.
### 🔐 Authentication APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/register` | Register a user. |
| POST | `/auth/login` | Login a user. |
| GET | `/oauth2/authorization/google` | Start Google OAuth2 login. |
### 📦 Shipment APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/shipments` | Create a shipment. |
| GET | `/api/shipments/{id}` | Retrieve a shipment by ID. |
| GET | `/api/shipments/tracking/{trackingNumber}` | Retrieve shipment tracking information. |
| PUT | `/api/shipments/{id}` | Update a shipment. |
| PATCH | `/api/shipments/{id}/cancel` | Cancel an eligible shipment. |
| POST | `/api/shipments/estimate` | Estimate shipment price. |
| GET | `/api/shipments/tracking/{trackingNumber}/history` | Retrieve tracking history. |
| PATCH | `/api/shipments/{shipmentId}/status` | Update status through the status service route. |
| GET | `/api/shipments/my` | Retrieve current customer's paginated shipments. |
### 🛡️ Admin APIs
| Method | Endpoint | Description |
|---|---|---|
| PATCH | `/api/admin/shipments/{shipmentId}/assign` | Assign shipment. |
| PATCH | `/api/admin/shipments/{shipmentId}/emergency-assign` | Emergency assignment. |
| GET | `/api/admin/shipments` | Search shipments. |
| GET | `/api/admin/shipments/analytics` | Shipment analytics. |
| GET | `/api/admin/dashboard/analytics` | Dashboard analytics. |
| GET | `/api/admin/payments/analytics` | Revenue and payment analytics. |
| GET | `/api/admin/analytics/date-wise-trends` | Date-wise trends. |
| GET | `/api/admin/ratings` | Ratings list. |
| GET | `/api/admin/ratings/statistics` | Rating statistics. |
| GET | `/api/admin/cod-settlements/pending` | Pending COD settlements. |
| PATCH | `/api/admin/cod-settlements/{shipmentId}/settle` | Settle COD. |
| GET | `/api/admin/cod-settlements/report` | COD settlement report. |
| POST | `/api/admin/pricing` | Create/update pricing configuration. |
| GET | `/api/admin/pricing/active` | Get active pricing configuration. |
| POST | `/api/admin/payments/{paymentId}/refund` | Refund payment. |
| GET | `/api/admin/reports/{report}/export` | Download CSV report. |
### 🏢 Hub APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/admin/hubs` | Create hub. |
| GET | `/api/admin/hubs` | List hubs. |
| GET | `/api/admin/hubs/{hubId}` | Get hub. |
| PUT | `/api/admin/hubs/{hubId}` | Update hub. |
| PATCH | `/api/admin/hubs/{hubId}/deactivate` | Deactivate hub. |
| PATCH | `/api/admin/hubs/{hubId}/operators/{userId}` | Assign hub operator. |
| PATCH | `/api/admin/hubs/{hubId}/agents/{userId}` | Associate delivery agent. |
### 🧑‍💼 Hub Operator APIs
| Method | Endpoint | Description |
|---|---|---|
| PATCH | `/api/hub/shipments/{shipmentId}/assign` | Assign delivery agent. |
| PATCH | `/api/hub/shipments/{shipmentId}/reassign` | Reassign delivery agent. |
| PATCH | `/api/hub/shipments/{shipmentId}/retry` | Retry delivery assignment. |
| PATCH | `/api/hub/shipments/{shipmentId}/pickup-from-hub` | Mark pickup from hub. |
| PATCH | `/api/hub/automatic-assignment` | Toggle automatic assignment. |
| PATCH | `/api/hub/shipments/{shipmentId}/receive` | Receive shipment at hub. |
| PATCH | `/api/hub/shipments/{shipmentId}/dispatch` | Dispatch shipment from hub. |
### 🚚 Delivery APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/delivery/shipments` | List assigned shipments. |
| PATCH | `/api/delivery/shipments/{shipmentId}/accept` | Accept assignment. |
| PATCH | `/api/delivery/shipments/{shipmentId}/reject` | Reject assignment. |
| PATCH | `/api/delivery/shipments/{shipmentId}/pickup` | Mark pickup. |
| PATCH | `/api/delivery/shipments/{shipmentId}/in-transit` | Mark in transit. |
| PATCH | `/api/delivery/shipments/{shipmentId}/out-for-delivery` | Mark out for delivery. |
| PATCH | `/api/delivery/shipments/{shipmentId}/deliver` | Verify OTP and complete delivery. |
| PATCH | `/api/delivery/shipments/{shipmentId}/failed-delivery` | Record failed delivery. |
| GET | `/api/delivery/statistics` | Agent statistics. |
| GET | `/api/delivery/shipments/cod` | Assigned COD shipments. |
| PATCH | `/api/delivery/shipments/{shipmentId}/cod-collection` | Record COD collection. |
### 💳 Payment APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customer/payments/shipments/{shipmentId}/order` | Create payment order. |
| POST | `/api/customer/payments/verify` | Verify payment. |
| GET | `/api/customer/payments/my` | List current customer's payments. |
| POST | `/api/admin/payments/{paymentId}/refund` | Initiate refund. |
| POST | `/api/webhooks/razorpay` | Razorpay webhook. |
### 🧾 Invoice APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/invoices/{invoiceId}` | Retrieve invoice by ID. |
| GET | `/api/invoices/shipment/{shipmentId}` | Retrieve invoice by shipment. |
| GET | `/api/invoices/number/{invoiceNumber}` | Retrieve invoice by number. |
### ⭐ Rating APIs
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/customer/ratings/{shipmentId}` | Submit shipment rating. |
| GET | `/api/customer/ratings/my` | Retrieve current customer's ratings. |
| GET | `/api/customer/ratings/shipment/{shipmentId}` | Retrieve shipment rating. |
| GET | `/api/admin/ratings` | Administrative rating list. |
| GET | `/api/admin/ratings/statistics` | Rating statistics. |
### 🔔 Notification APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/customer/notifications` | List notifications. |
| GET | `/api/customer/notifications/unread` | List unread notifications. |
| GET | `/api/customer/notifications/unread-count` | Count unread notifications. |
| PATCH | `/api/customer/notifications/{notificationId}/read` | Mark one notification read. |
| PATCH | `/api/customer/notifications/read-all` | Mark all notifications read. |
### 📊 Analytics and Export APIs
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/admin/dashboard/analytics` | Dashboard analytics. |
| GET | `/api/admin/shipments/analytics` | Shipment analytics. |
| GET | `/api/admin/payments/analytics` | Revenue/payment analytics. |
| GET | `/api/admin/analytics/date-wise-trends` | Date-wise trends. |
| GET | `/api/admin/cod-settlements/report` | COD settlement report. |
| GET | `/api/admin/reports/{report}/export` | CSV report export. |
### API Reference Notes
Some endpoints accept query parameters or request bodies. Use the controller method signature and DTO definition as the final reference for exact parameter names and field names. The examples in this README show route structure and common usage, not every possible request field. The backend source is authoritative if an implementation changes after this README is updated.

---
## ⚙️ Local Setup
Follow these steps to run the backend locally.
### Prerequisites
Install the following tools before starting:
- JDK 17.
- Maven, or use the included Maven Wrapper.
- MongoDB Community Server or a compatible MongoDB deployment.
- Git.
- Postman or another REST API client.
- An IDE such as IntelliJ IDEA, Eclipse, or Spring Tool Suite.
### 1. Clone the Repository
```bash
git clone <YOUR_REPOSITORY_URL>
cd logistics-platform
```
Replace the repository URL with the actual Git remote URL.
### 2. Verify Java
```bash
java -version
```
The project targets Java 17. Make sure `JAVA_HOME` points to a JDK 17 installation.
### 3. Verify Maven
```bash
mvn -version
```
The Maven Wrapper can be used if Maven is not installed globally.
### 4. Start MongoDB
Start the MongoDB service locally. The default configured URI is:
```text
mongodb://localhost:27017/logistics_platform
```
Create the database automatically by connecting the application, or create it through your MongoDB tooling.
### 5. Configure Environment Variables
Set the required JWT secret and any external integration credentials used in your environment. Do not paste real credentials into this README.
### 6. Configure Google OAuth2
Create a Google OAuth 2.0 client in Google Cloud Console. Set the client ID and client secret as environment variables. Register the correct local callback URL in the Google OAuth client configuration. The callback URL must match the Spring Security OAuth2 callback route for the configured registration.
### 7. Configure Razorpay
Set Razorpay key and webhook secrets when testing payment functionality. Use test credentials for local development. Configure the webhook URL in the Razorpay dashboard when testing webhook events.

---
## ⚙️ Configuration
The current `application.properties` includes the following configuration keys.
| Property | Value / Environment source | Description |
|---|---|---|
| `spring.application.name` | `logistics-platform` | Application name. |
| `server.port` | `8081` | HTTP server port. |
| `springdoc.swagger-ui.path` | `/swagger-ui.html` | Swagger UI path. |
| `springdoc.api-docs.enabled` | `true` | Enables API docs. |
| `springdoc.swagger-ui.enabled` | `true` | Enables Swagger UI. |
| `jwt.secret` | `${JWT_SECRET}` | JWT signing secret. |
| `jwt.access-token-expiration` | `86400000` | Access token expiry in milliseconds. |
| `jwt.refresh-token-expiration` | `604800000` | Refresh token expiry in milliseconds. |
| `spring.data.mongodb.uri` | Local MongoDB URI | MongoDB connection string. |
| Google client ID | `${GOOGLE_CLIENT_ID}` | Google OAuth client ID. |
| Google client secret | `${GOOGLE_CLIENT_SECRET}` | Google OAuth client secret. |
| `razorpay.key-id` | `${RAZORPAY_KEY_ID:}` | Razorpay key ID. |
| `razorpay.key-secret` | `${RAZORPAY_KEY_SECRET:}` | Razorpay secret. |
| `razorpay.webhook-secret` | `${RAZORPAY_WEBHOOK_SECRET:}` | Razorpay webhook secret. |
### Environment Variables
```env
JWT_SECRET=replace_with_a_long_random_secret
GOOGLE_CLIENT_ID=your_google_client_id
GOOGLE_CLIENT_SECRET=your_google_client_secret
RAZORPAY_KEY_ID=your_razorpay_test_key_id
RAZORPAY_KEY_SECRET=your_razorpay_test_key_secret
RAZORPAY_WEBHOOK_SECRET=your_razorpay_webhook_secret
```
The values above are placeholders. Do not commit a populated `.env` file containing real credentials.
### MongoDB URI Override
The checked-in properties file currently uses a local MongoDB URI. For deployment, configure a managed MongoDB connection string through an environment-specific property override or deployment configuration. Ensure the database user has only the permissions required by the application.
### Active Profile
The current properties file sets the active profile to `dev`. Review profile-specific beans before deploying to production. In particular, verify notification and OTP delivery behavior for the active profile.

---
## 🏗️ Build the Project
### Windows
```bash
mvnw.cmd clean package
```
Or, if Maven is installed:
```bash
mvn clean package
```
### macOS / Linux
```bash
./mvnw clean package
```
Or:
```bash
mvn clean package
```
### Build Output
Maven creates compiled classes and packaged artifacts under the `target` directory. The exact JAR name follows the Maven artifact and version configuration.
### Clean Build
```bash
mvn clean
```
A clean build removes generated build output before compilation.

---
## ▶️ Running the Application
### Windows
```bash
mvnw.cmd spring-boot:run
```
### macOS / Linux
```bash
./mvnw spring-boot:run
```
### Run the Packaged JAR
```bash
java -jar target/logistics-platform-0.0.1-SNAPSHOT.jar
```
The server listens on port `8081` by default. Base URL:
```text
http://localhost:8081
```
### Verify Startup
Check the console for successful Spring Boot startup. Confirm that MongoDB connects successfully. Confirm that the application reports the configured port. If the application exits during startup, inspect the first root-cause exception rather than only the final shutdown message.

---
## 📘 API Documentation
The project enables Springdoc API documentation. Swagger UI is configured at:
```text
http://localhost:8081/swagger-ui.html
```
The API docs endpoint is enabled through Springdoc configuration. Swagger availability depends on successful application startup and the configured dependencies. Use Swagger for route discovery and Postman for repeatable end-to-end workflows.

---
## 🧪 Testing
The project includes a Maven test dependency through `spring-boot-starter-test`. It also includes `spring-security-test`. The current source archive contains focused tests for analytics, invoice workflows, audit logs, shipment search, and report export.
### Test Command
```bash
mvn test
```
On Windows, the Maven Wrapper can be used:
```bash
mvnw.cmd test
```
On macOS/Linux:
```bash
./mvnw test
```
### Current Test Areas in the Source Archive
| Test class | Area |
|---|---|
| `InvoiceEntityTest` | Invoice entity behavior. |
| `InvoiceSnapshotServiceTest` | Invoice snapshot service. |
| `InvoiceNumberServiceImplTest` | Invoice numbering. |
| `InvoiceServiceImplTest` | Invoice generation service. |
| `InvoiceRetrievalServiceImplTest` | Invoice retrieval. |
| `AuditLogRepositoryTest` | Audit log repository. |
| `AuditLogServiceTest` | Audit log service. |
| `AdminDashboardAnalyticsServiceImplTest` | Dashboard analytics. |
| `ShipmentAnalyticsServiceImplTest` | Shipment analytics. |
| `RevenuePaymentAnalyticsServiceImplTest` | Revenue/payment analytics. |
| `DateWiseTrendsServiceImplTest` | Date-wise trends. |
| `ShipmentSearchServiceTest` | Shipment search. |
| `ReportExportServiceTest` | CSV report export. |
The source archive also contains the standard Spring Boot application context test class.
### Testing Notes
A test file being present does not by itself prove that the test passes in every environment. Run the test suite against the current code and configuration before release. Some tests may require MongoDB or configured test doubles depending on their implementation. Do not report a test as passing unless it has been executed successfully.

---
## 🧪 Postman Testing Workflow
The following workflow provides a practical sequence for manual API verification.
### Step 1 — Start Dependencies
- Start MongoDB.
- Configure required environment variables.
- Start the Spring Boot application.
- Confirm the application is listening on port `8081`.
### Step 2 — Create a Customer
Send a registration request to `/auth/register`. Use the request fields defined by `RegisterRequestDto`. Save the returned authentication token if registration returns one.
### Step 3 — Login
Send a login request to `/auth/login`. Use the fields defined by `LoginRequestDto`. Copy the access token from the response.
### Step 4 — Configure Postman Authorization
Select Bearer Token authorization. Paste the access token. Use the customer token for customer operations. Use separate accounts and tokens for administrator, hub operator, and delivery agent testing.
### Step 5 — Estimate Shipment Price
Send a request to `POST /api/shipments/estimate`. Use a valid price-estimate request DTO. Verify that the backend returns the calculated amount.
### Step 6 — Create Shipment
Send a request to `POST /api/shipments`. Use valid sender, receiver, and package information. Save the shipment ID and tracking number from the response.
### Step 7 — Retrieve Shipment
Call `GET /api/shipments/{id}`. Verify that the shipment belongs to the authenticated customer.
### Step 8 — Track Shipment
Call `GET /api/shipments/tracking/{trackingNumber}`. Call the tracking history endpoint. Verify that the returned timeline matches recorded shipment events.
### Step 9 — Test Customer Pagination
Call `GET /api/shipments/my?page=0&size=10`. Call the same endpoint with a status filter. Verify page metadata and filtered results.
### Step 10 — Test Administrative Search
Authenticate as an administrator. Call `/api/admin/shipments` with one or more supported filters. Verify that the endpoint rejects a non-admin token.
### Step 11 — Test Hub Workflow
Authenticate as a hub operator assigned to the target hub. Test receive, assignment, dispatch, and retry operations according to shipment state. Verify that cross-hub operations are rejected.
### Step 12 — Test Delivery Agent Workflow
Authenticate as the assigned delivery agent. Test accept or reject assignment. Test pickup, in-transit, and out-for-delivery operations. Test failed delivery with a valid failure request.
### Step 13 — Test OTP Delivery Completion
Use the OTP workflow configured for the current development profile. Submit an invalid OTP and verify rejection. Submit a valid test OTP and verify that delivery completes. Do not use development OTP logging in production.
### Step 14 — Test Online Payment
Configure Razorpay test credentials. Create a payment order. Complete the provider test flow. Verify the payment using the backend verification endpoint. Test webhook signature validation separately.
### Step 15 — Test COD Collection
Authenticate as the assigned delivery agent. Retrieve assigned COD shipments. Submit a collection request for an eligible shipment. Verify the collection status.
### Step 16 — Test COD Settlement
Authenticate as administrator. Retrieve pending settlements. Settle an eligible shipment. Retrieve the COD settlement report.
### Step 17 — Test Invoice Retrieval
Retrieve invoice by invoice ID, shipment ID, or invoice number. Verify that the invoice corresponds to the expected shipment snapshot.
### Step 18 — Test Rating
Authenticate as the customer who owns a delivered shipment. Submit one rating. Verify that a duplicate rating is rejected. Verify that a rating cannot be submitted for an undelivered shipment.
### Step 19 — Test Notifications
Retrieve notifications for the authenticated customer. Retrieve unread notifications and unread count. Mark one notification as read. Mark all notifications as read. Verify that the unread count changes accordingly.
### Step 20 — Test Analytics and Exports
Authenticate as administrator. Call dashboard, shipment, payment, and date-wise analytics endpoints. Download each supported CSV report. Open the CSV in a spreadsheet application and verify headers and data.

---
## 🔍 Troubleshooting
### Application Cannot Connect to MongoDB
Confirm that MongoDB is running. Confirm the configured URI is correct. Confirm that the database host and port are reachable. Confirm credentials and database permissions for a remote deployment.
### Port 8081 Is Already in Use
Stop the other process using port `8081` or change the configured server port. If the port is changed, update Postman and frontend environment configuration accordingly.
### JWT Secret Is Missing
The application expects `JWT_SECRET` to be configured. Set the variable in the terminal or deployment environment before starting the application. Use a long random secret.
### Google OAuth Login Fails
Verify `GOOGLE_CLIENT_ID`. Verify `GOOGLE_CLIENT_SECRET`. Verify the authorized redirect URI in Google Cloud Console. Verify that the configured application URL matches the redirect URI. Check OAuth callback logs for the underlying error.
### Razorpay Order Creation Fails
Verify the Razorpay key ID and secret. Use test keys for local development. Verify that the shipment has a valid backend-calculated payable amount. Inspect the provider response and application logs.
### Razorpay Webhook Is Rejected
Verify the configured webhook secret. Verify the webhook signature calculation. Ensure the webhook endpoint receives the raw payload required by the signature verification implementation. Use the provider dashboard to inspect webhook delivery attempts.
### API Returns 401
Verify that the bearer token is present. Verify that the token has not expired. Verify the Authorization header format. Authenticate again if the access token is no longer valid.
### API Returns 403
Verify that the account has the required role. Verify that the user is associated with the relevant hub or shipment assignment. Do not attempt to bypass authorization through a different request body.
### Shipment Transition Is Rejected
Check the current shipment status. Check the allowed transition for the operation. Check whether the shipment is assigned to the authenticated agent. Check whether the shipment belongs to the hub operator's hub.
### Duplicate Rating Error
A shipment can receive only one rating. Check whether the shipment already has a rating record.
### CSV Export Returns Bad Request
Use one of the supported report names:
- `dashboard`
- `shipments`
- `payments`
- `date-wise-trends`
- `cod-settlements`
Check the date range and optional delivery-agent filter.
### Notification Delivery Does Not Reach a Phone or Email
The current project includes in-app notification persistence. Real external email/SMS/push delivery remains an integration task. Check the notification record APIs separately from external provider delivery.

---
## 🚀 Deployment Notes
The backend can be deployed as a Spring Boot application with a reachable MongoDB instance. The production environment must provide all required secrets and integration configuration.
### Deployment Requirements
- Java 17 runtime.
- Packaged Spring Boot JAR.
- MongoDB connection URI.
- JWT secret.
- Google OAuth credentials if Google login is enabled.
- Razorpay credentials if online payments are enabled.
- HTTPS endpoint for public application access.
- Correct OAuth redirect URI.
- Correct Razorpay webhook URL and secret.
- Production-safe logging configuration.
### Production Readiness Checklist
- Replace local MongoDB URI with managed database URI.
- Configure database authentication and network access restrictions.
- Configure a strong JWT secret.
- Configure OAuth credentials for the production domain.
- Configure Razorpay live credentials only after payment testing and approval.
- Validate webhook signature handling.
- Disable development-only OTP logging.
- Integrate real SMS delivery for OTP and shipment notifications.
- Integrate real email delivery if required.
- Configure push notifications if required by the frontend.
- Configure CORS for the deployed frontend origin.
- Use HTTPS.
- Review Actuator exposure and access controls.
- Review application logs for sensitive data.
- Run automated tests before deployment.
- Test role-based access with separate accounts.
- Test backup and recovery for MongoDB.
- Configure monitoring and alerting.
### CORS
The project includes a dedicated CORS configuration class. Update allowed origins to match the actual frontend deployment domain. Do not use unrestricted origins with credentials in production.
### Frontend Integration
The frontend is not included in this repository snapshot. When the frontend is developed, it should use the backend base URL through environment configuration. The frontend must store and send authentication tokens securely. The frontend must not attempt to implement backend authorization rules on its own.
### Deployment Platform
The repository does not hard-code a single hosting provider. Any platform capable of running the Java application and connecting to MongoDB can be evaluated. The selected platform must support environment variables, persistent logs, HTTPS, and outbound connectivity to required external providers.

---
## 🗺️ Remaining Work and Roadmap
The core backend feature set is implemented in the current source snapshot. The remaining milestone work is focused on real external notification delivery and frontend development.
### Remaining Item 1 — Real Notification Integration
**Status: Pending integration**
The in-app notification model and customer APIs are implemented. The remaining work is to connect real external delivery providers. Suggested sequence:
1. Decide which notification channels are required for the first release.
2. Select an email provider if email delivery is required.
3. Select an SMS provider for OTP and shipment updates.
4. Store provider credentials as environment secrets.
5. Implement provider adapters.
6. Connect shipment lifecycle events to delivery dispatch.
7. Add retry and failure handling.
8. Add provider integration tests.
9. Verify delivery in a provider sandbox.
10. Verify production templates and sender configuration.
### Remaining Item 2 — Frontend Development
**Status: Pending implementation**
The frontend is a separate application and is not present in the current backend source archive. Suggested frontend areas:
- Customer registration and login.
- Google login flow.
- Customer dashboard.
- Shipment creation form.
- Price estimate display.
- Shipment list and filters.
- Shipment detail and tracking timeline.
- Payment checkout and payment result handling.
- Invoice details.
- Rating and feedback form.
- Notification center.
- Admin dashboard.
- Hub management screens.
- Hub operator shipment operations.
- Delivery-agent shipment workflow.
- COD collection and settlement screens.
- Analytics and CSV report downloads.
### Frontend Integration Principles
- Use the backend APIs as the source of truth.
- Keep role-specific screens separate.
- Handle 401 and 403 responses clearly.
- Do not trust frontend-calculated prices.
- Do not expose administrative controls to unauthorized roles.
- Keep API base URLs configurable.
- Use HTTPS in production.
- Provide loading, empty, success, and error states.
### Completed Backend Milestones
| Milestone | Status |
|---|---|
| Authentication and role security | ✅ Completed |
| Shipment lifecycle | ✅ Completed |
| Pricing engine | ✅ Completed |
| Hub management and operations | ✅ Completed |
| Delivery-agent workflow | ✅ Completed |
| Assignment and retry workflows | ✅ Completed |
| OTP delivery verification logic | ✅ Completed |
| Online payment and COD workflows | ✅ Completed |
| Invoice management | ✅ Completed |
| Rating and feedback | ✅ Completed |
| Audit logging | ✅ Completed |
| Search, filtering, and pagination | ✅ Completed |
| Analytics and CSV report export | ✅ Completed |
| In-app notification records and APIs | ✅ Implemented |
| Real external notification delivery | 🟡 Pending |
| Frontend | ⏳ Pending |
| Phase 13 — Customer features | ✅ Core completed |
| Phase 14 — Admin system | ✅ Core completed |
| Phase 15 — Hub operator | ✅ Core completed |
| Phase 16 — Notifications (in-app) | 🟡 External delivery pending |
| Phase 17 — Invoice and receipt | ✅ Core completed |
| Phase 18 — Rating and feedback | ✅ Completed |
| Phase 19 — Reports and analytics | ✅ Core completed |
| Phase 20 — Audit logs | ✅ Completed |
| Phase 21 — Search, filtering, and pagination | ✅ Completed |
| Phase 22 — Production engineering | 🟡 In progress |

---
## 📚 Business Rules
This section summarizes important rules enforced by the backend.
### Authentication
- Protected routes require authentication.
- Role-specific routes require the corresponding role.
- Passwords are encoded before persistence.
- JWT secrets must be externalized.
### Shipment Ownership
- Customers operate on their own shipments.
- Customer identity is derived from the authenticated principal.
- Public tracking exposes only tracking-appropriate information.
- Administrative access is role-protected.
### Pricing
- The backend calculates shipment prices.
- The client is not authoritative for payable amounts.
- Pricing configuration is managed by administrators.
- Payment orders use trusted backend values.
### Shipment Lifecycle
- State changes must follow the allowed workflow.
- Delivery actions use dedicated endpoints.
- Invalid transitions must be rejected.
- Exceptional states must not continue through ordinary progression.
### Hub Ownership
- Hub operators are associated with hubs.
- Hub-level actions validate hub responsibility.
- An operator must not operate on unrelated hub shipments.
### Assignment
- Assignment and shipment status are separate concepts.
- Assignment operations validate the current workflow state.
- Reassignment and retry are controlled operations.
- Administrative emergency assignment is separately protected.
### Delivery
- Agents act on assigned shipments.
- Delivery completion requires OTP verification.
- Failed delivery is recorded as an attempt.
- Failed delivery and successful delivery are distinct outcomes.
### COD
- COD collection is performed through the delivery workflow.
- COD settlement is an administrative workflow.
- Collection and settlement states are separate.
- Pending settlement reports must reflect unsettled collections.
### Invoice
- Invoice records are associated with shipment data.
- Invoice numbering is handled by a dedicated service.
- Invoice snapshots preserve invoice-relevant information.
### Rating
- Only the shipment owner can rate the shipment.
- The shipment must be delivered.
- One rating is allowed per shipment.
### Notifications
- Notification records belong to a recipient.
- A customer can only manage their own notification records.
- Read state is tracked per notification.
- External delivery is a separate integration from in-app persistence.

---
## 🧰 Development Tools
Recommended development tools include:
- IntelliJ IDEA, Eclipse, or Spring Tool Suite.
- JDK 17.
- Maven Wrapper.
- MongoDB Community Server.
- MongoDB Compass.
- Postman.
- Git and GitHub.
- Google Cloud Console for OAuth configuration.
- Razorpay dashboard for payment testing.
### Useful Commands
```bash
# Check Java
java -version
# Check Maven
mvn -version
# Run tests
mvn test
# Build the project
mvn clean package
# Run the application
mvn spring-boot:run
```
### Git Workflow
Use feature branches for significant changes. Run tests before committing. Keep secrets out of commits. Use descriptive commit messages. Review the diff before pushing changes.

---
## 🤝 Contributing
Contributions should preserve the existing layered architecture.
### Contribution Guidelines
1. Create a feature branch.
2. Keep controllers focused on HTTP concerns.
3. Place business logic in services.
4. Use DTOs for request and response payloads.
5. Add validation for new request fields.
6. Add tests for business rules.
7. Protect new endpoints with appropriate authorization.
8. Update this README when API contracts change.
9. Run the test suite.
10. Submit a clear pull request description.
### Code Quality Expectations
- Follow consistent Java naming conventions.
- Avoid unnecessary duplication.
- Use constructor injection.
- Keep methods focused.
- Avoid logging secrets or personal data.
- Use meaningful exception messages.
- Validate ownership and role boundaries.
- Prefer explicit domain enums over arbitrary strings.

---
## 🔒 Security Notice
Do not commit credentials, tokens, private keys, or production secrets. Do not expose customer personal information through public tracking endpoints. Do not log passwords, JWTs, OTP values, Razorpay secrets, or OAuth secrets. Use HTTPS for deployed environments. Validate webhook signatures before processing payment events. Review access control whenever a new controller or route is added. Report security issues privately to the repository maintainer rather than publishing exploit details.

---
## 📄 License
No license is declared in the inspected project source archive. Add a `LICENSE` file and update this section if the project is intended for public reuse. Until a license is added, do not assume that the repository grants broad reuse or redistribution rights.

---
## 👤 Author
### Lovish Saluja
B.Tech Computer Science and Engineering Technical focus:
- Java.
- Spring Boot backend development.
- REST API design.
- Spring Security and JWT.
- MongoDB.
- Data structures and algorithms.
- Backend system design.
### Project
**Logistics Platform** A production-oriented logistics and shipment management backend focused on secure workflows, shipment operations, payments, analytics, and maintainable backend architecture.

---
## 📌 Final Project Summary
The Logistics Platform backend includes the major operational workflows required for a logistics and shipment management system. Customers can create and track shipments, administrators can configure pricing and manage hubs, hub operators can coordinate shipment movement, and delivery agents can complete assigned deliveries. The backend also supports OTP-verified delivery, failed delivery attempts, online payments, COD collection and settlement, invoice management, ratings, audit logs, search, analytics, and CSV exports. In-app notifications are persisted and can be managed through customer APIs. The two remaining project deliverables are:
1. Real external notification delivery through the required email/SMS/push providers.
2. Frontend development and integration with the backend APIs.
All other backend modules described in this README are treated as completed for the current project milestone.

---
## 🧾 Detailed Endpoint Catalogue
This catalogue expands the route overview with controller-level request and response information. Always confirm exact DTO fields in the source before constructing a request.
### 1. `POST /auth/register`
**Purpose:** Register a local account. **Access:** Public. **Request:** RegisterRequestDto. **Response:** AuthResponseDto. **Behavior:** Creates a user through AuthService and returns the authentication response. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 2. `POST /auth/login`
**Purpose:** Authenticate a local account. **Access:** Public. **Request:** LoginRequestDto. **Response:** AuthResponseDto. **Behavior:** Validates credentials and returns the authentication response. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 3. `POST /api/shipments`
**Purpose:** Create a shipment. **Access:** Authenticated customer. **Request:** ShipmentCreateRequestDto. **Response:** ShipmentResponseDto. **Behavior:** Validates shipment input, calculates backend pricing, and persists the shipment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 4. `GET /api/shipments/{id}`
**Purpose:** Retrieve shipment details. **Access:** Authenticated. **Request:** Path variable: id. **Response:** ShipmentResponseDto. **Behavior:** Retrieves a shipment by its identifier subject to service authorization rules. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 5. `GET /api/shipments/tracking/{trackingNumber}`
**Purpose:** Retrieve tracking information. **Access:** Tracking access. **Request:** Path variable: trackingNumber. **Response:** ShipmentTrackingResponseDto. **Behavior:** Looks up shipment tracking information using the tracking number. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 6. `PUT /api/shipments/{id}`
**Purpose:** Update shipment details. **Access:** Authenticated customer. **Request:** ShipmentUpdateRequestDto. **Response:** ShipmentResponseDto. **Behavior:** Updates supported shipment information after business-rule validation. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 7. `PATCH /api/shipments/{id}/cancel`
**Purpose:** Cancel an eligible shipment. **Access:** Authenticated customer. **Request:** Path variable: id. **Response:** Shipment response. **Behavior:** Requests cancellation through the shipment service. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 8. `POST /api/shipments/estimate`
**Purpose:** Estimate shipment price. **Access:** Authenticated. **Request:** PriceEstimateRequestDto. **Response:** PriceEstimateResponseDto. **Behavior:** Calculates a server-side estimate using the active pricing rules. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 9. `GET /api/shipments/tracking/{trackingNumber}/history`
**Purpose:** Retrieve tracking history. **Access:** Tracking access. **Request:** Path variable: trackingNumber. **Response:** List of TrackingHistoryDto. **Behavior:** Returns the recorded shipment tracking timeline. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 10. `PATCH /api/shipments/{shipmentId}/status`
**Purpose:** Update shipment status. **Access:** Authenticated / service rules. **Request:** ShipmentStatusUpdateRequestDto. **Response:** Shipment response. **Behavior:** Routes status change through the shipment status service. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 11. `GET /api/shipments/my`
**Purpose:** List own shipments. **Access:** Authenticated customer. **Request:** status, page, size. **Response:** PageResponse<ShipmentSummaryDto>. **Behavior:** Uses the authenticated principal and optional status filter. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 12. `GET /api/admin/shipments`
**Purpose:** Search shipments. **Access:** ADMIN. **Request:** status, fromDate, toDate, customerId, agentId, hubId, priority, trackingNumber, page, size. **Response:** PageResponse<ShipmentSummaryDto>. **Behavior:** Runs administrative multi-filter shipment search. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 13. `PATCH /api/admin/shipments/{shipmentId}/assign`
**Purpose:** Assign a shipment. **Access:** ADMIN. **Request:** AssignShipmentRequestDto. **Response:** No content / service result. **Behavior:** Performs administrator assignment subject to assignment rules. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 14. `PATCH /api/admin/shipments/{shipmentId}/emergency-assign`
**Purpose:** Emergency assignment. **Access:** ADMIN. **Request:** EmergencyAssignmentRequestDto. **Response:** No content / service result. **Behavior:** Uses the privileged emergency assignment workflow. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 15. `GET /api/admin/dashboard/analytics`
**Purpose:** Dashboard summary. **Access:** ADMIN. **Request:** None. **Response:** AdminDashboardAnalyticsDto. **Behavior:** Returns shipment and user summary metrics. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 16. `GET /api/admin/shipments/analytics`
**Purpose:** Shipment analytics. **Access:** ADMIN. **Request:** None. **Response:** ShipmentAnalyticsDto. **Behavior:** Returns shipment totals, rates, and status distribution. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 17. `GET /api/admin/payments/analytics`
**Purpose:** Payment analytics. **Access:** ADMIN. **Request:** None. **Response:** RevenuePaymentAnalyticsDto. **Behavior:** Returns online payment and COD financial metrics. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 18. `GET /api/admin/analytics/date-wise-trends`
**Purpose:** Date-wise analytics. **Access:** ADMIN. **Request:** startDate, endDate. **Response:** DateWiseTrendsDto. **Behavior:** Returns daily shipment, payment, revenue, refund, and COD trend values. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 19. `POST /api/admin/pricing`
**Purpose:** Create pricing configuration. **Access:** ADMIN. **Request:** PricingConfigRequestDto. **Response:** PricingConfigResponseDto. **Behavior:** Persists pricing configuration through the pricing service. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 20. `GET /api/admin/pricing/active`
**Purpose:** Get active pricing configuration. **Access:** ADMIN. **Request:** None. **Response:** PricingConfigResponseDto. **Behavior:** Returns the active pricing configuration. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 21. `POST /api/admin/hubs`
**Purpose:** Create hub. **Access:** ADMIN. **Request:** HubCreateRequestDto. **Response:** HubResponseDto. **Behavior:** Creates a hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 22. `GET /api/admin/hubs`
**Purpose:** List hubs. **Access:** ADMIN. **Request:** None. **Response:** List of HubResponseDto. **Behavior:** Returns hubs managed by the administrative hub service. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 23. `GET /api/admin/hubs/{hubId}`
**Purpose:** Get hub. **Access:** ADMIN. **Request:** hubId. **Response:** HubResponseDto. **Behavior:** Retrieves one hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 24. `PUT /api/admin/hubs/{hubId}`
**Purpose:** Update hub. **Access:** ADMIN. **Request:** HubCreateRequestDto / controller DTO. **Response:** HubResponseDto. **Behavior:** Updates hub information. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 25. `PATCH /api/admin/hubs/{hubId}/deactivate`
**Purpose:** Deactivate hub. **Access:** ADMIN. **Request:** hubId. **Response:** Hub response. **Behavior:** Deactivates the selected hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 26. `PATCH /api/admin/hubs/{hubId}/operators/{userId}`
**Purpose:** Assign hub operator. **Access:** ADMIN. **Request:** hubId, userId. **Response:** Hub response. **Behavior:** Associates the user with the selected hub as operator. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 27. `PATCH /api/admin/hubs/{hubId}/agents/{userId}`
**Purpose:** Associate delivery agent. **Access:** ADMIN. **Request:** hubId, userId. **Response:** Hub response. **Behavior:** Associates the delivery agent with the selected hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 28. `PATCH /api/hub/shipments/{shipmentId}/assign`
**Purpose:** Assign delivery agent. **Access:** HUB_OPERATOR or ADMIN at URL; method role rules apply. **Request:** deliveryAgentId query parameter. **Response:** No content. **Behavior:** Assigns a shipment from the hub workflow. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 29. `PATCH /api/hub/shipments/{shipmentId}/reassign`
**Purpose:** Reassign delivery agent. **Access:** HUB_OPERATOR or ADMIN at URL; method role rules apply. **Request:** deliveryAgentId query parameter. **Response:** No content. **Behavior:** Reassigns a shipment through hub operations. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 30. `PATCH /api/hub/shipments/{shipmentId}/retry`
**Purpose:** Retry assignment. **Access:** HUB_OPERATOR. **Request:** deliveryAgentId query parameter. **Response:** No content. **Behavior:** Retries an eligible failed delivery assignment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 31. `PATCH /api/hub/shipments/{shipmentId}/pickup-from-hub`
**Purpose:** Mark pickup from hub. **Access:** HUB_OPERATOR. **Request:** shipmentId. **Response:** No content. **Behavior:** Records the pickup-from-hub decision. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 32. `PATCH /api/hub/automatic-assignment`
**Purpose:** Toggle automatic assignment. **Access:** HUB_OPERATOR. **Request:** AutomaticAssignmentToggleRequestDto. **Response:** No content. **Behavior:** Changes the automatic-assignment setting. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 33. `PATCH /api/hub/shipments/{shipmentId}/receive`
**Purpose:** Receive shipment. **Access:** HUB_OPERATOR. **Request:** shipmentId. **Response:** No content. **Behavior:** Marks a shipment as received at the hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 34. `PATCH /api/hub/shipments/{shipmentId}/dispatch`
**Purpose:** Dispatch shipment. **Access:** HUB_OPERATOR. **Request:** shipmentId. **Response:** No content. **Behavior:** Marks a shipment as dispatched from the hub. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 35. `GET /api/delivery/shipments`
**Purpose:** List assigned shipments. **Access:** DELIVERY_AGENT. **Request:** None. **Response:** List of ShipmentSummaryDto. **Behavior:** Returns shipments assigned to the current delivery agent. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 36. `PATCH /api/delivery/shipments/{shipmentId}/accept`
**Purpose:** Accept assignment. **Access:** DELIVERY_AGENT. **Request:** shipmentId. **Response:** No content. **Behavior:** Accepts the current agent assignment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 37. `PATCH /api/delivery/shipments/{shipmentId}/reject`
**Purpose:** Reject assignment. **Access:** DELIVERY_AGENT. **Request:** shipmentId. **Response:** No content. **Behavior:** Rejects the current agent assignment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 38. `PATCH /api/delivery/shipments/{shipmentId}/pickup`
**Purpose:** Mark pickup. **Access:** DELIVERY_AGENT. **Request:** shipmentId. **Response:** No content. **Behavior:** Marks pickup through the delivery workflow. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 39. `PATCH /api/delivery/shipments/{shipmentId}/in-transit`
**Purpose:** Mark in transit. **Access:** DELIVERY_AGENT. **Request:** shipmentId. **Response:** No content. **Behavior:** Moves the shipment into the in-transit state. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 40. `PATCH /api/delivery/shipments/{shipmentId}/out-for-delivery`
**Purpose:** Mark out for delivery. **Access:** DELIVERY_AGENT. **Request:** shipmentId. **Response:** No content. **Behavior:** Moves the shipment into the out-for-delivery state. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 41. `PATCH /api/delivery/shipments/{shipmentId}/deliver`
**Purpose:** Complete delivery. **Access:** DELIVERY_AGENT. **Request:** DeliveryOtpVerificationRequestDto. **Response:** No content. **Behavior:** Verifies OTP and completes the delivery workflow. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 42. `PATCH /api/delivery/shipments/{shipmentId}/failed-delivery`
**Purpose:** Record failed delivery. **Access:** DELIVERY_AGENT. **Request:** FailedDeliveryRequestDto. **Response:** No content. **Behavior:** Records a failed delivery attempt. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 43. `GET /api/delivery/statistics`
**Purpose:** Get agent statistics. **Access:** DELIVERY_AGENT. **Request:** None. **Response:** AgentPerformanceStatsDto. **Behavior:** Returns performance statistics for the authenticated agent. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 44. `GET /api/delivery/shipments/cod`
**Purpose:** List assigned COD shipments. **Access:** DELIVERY_AGENT. **Request:** None. **Response:** List of AgentCodDetailsDto. **Behavior:** Returns COD shipments assigned to the current agent. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 45. `PATCH /api/delivery/shipments/{shipmentId}/cod-collection`
**Purpose:** Collect COD. **Access:** DELIVERY_AGENT. **Request:** CodCollectionRequestDto. **Response:** CodCollectionResponseDto. **Behavior:** Records COD collection details. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 46. `POST /api/customer/payments/shipments/{shipmentId}/order`
**Purpose:** Create payment order. **Access:** CUSTOMER. **Request:** shipmentId. **Response:** CreateOnlinePaymentResponseDto. **Behavior:** Creates a Razorpay order for a shipment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 47. `POST /api/customer/payments/verify`
**Purpose:** Verify payment. **Access:** CUSTOMER. **Request:** VerifyOnlinePaymentRequestDto. **Response:** OnlinePaymentResponseDto. **Behavior:** Verifies payment details and updates payment state. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 48. `GET /api/customer/payments/my`
**Purpose:** List own payments. **Access:** CUSTOMER. **Request:** None. **Response:** List of OnlinePaymentResponseDto. **Behavior:** Returns payments associated with the current customer. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 49. `POST /api/admin/payments/{paymentId}/refund`
**Purpose:** Refund payment. **Access:** ADMIN. **Request:** RefundPaymentRequestDto. **Response:** Payment response. **Behavior:** Initiates a refund through the online payment service. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 50. `POST /api/webhooks/razorpay`
**Purpose:** Razorpay webhook. **Access:** Public URL; signature validation required. **Request:** Provider webhook payload. **Response:** Webhook response. **Behavior:** Processes Razorpay webhook events after signature validation. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 51. `GET /api/invoices/{invoiceId}`
**Purpose:** Get invoice by ID. **Access:** Authenticated. **Request:** invoiceId. **Response:** Invoice response. **Behavior:** Retrieves invoice using its identifier. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 52. `GET /api/invoices/shipment/{shipmentId}`
**Purpose:** Get invoice by shipment. **Access:** Authenticated. **Request:** shipmentId. **Response:** Invoice response. **Behavior:** Retrieves the invoice associated with a shipment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 53. `GET /api/invoices/number/{invoiceNumber}`
**Purpose:** Get invoice by number. **Access:** Authenticated. **Request:** invoiceNumber. **Response:** Invoice response. **Behavior:** Retrieves invoice using its invoice number. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 54. `POST /api/customer/ratings/{shipmentId}`
**Purpose:** Submit rating. **Access:** CUSTOMER. **Request:** RatingRequestDto. **Response:** RatingResponseDto. **Behavior:** Submits one rating for an eligible delivered shipment. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 55. `GET /api/customer/ratings/my`
**Purpose:** List own ratings. **Access:** CUSTOMER. **Request:** None. **Response:** List of RatingResponseDto. **Behavior:** Returns ratings created by the current customer. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 56. `GET /api/customer/ratings/shipment/{shipmentId}`
**Purpose:** Get shipment rating. **Access:** CUSTOMER. **Request:** shipmentId. **Response:** RatingResponseDto. **Behavior:** Retrieves rating information subject to service access rules. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 57. `GET /api/admin/ratings`
**Purpose:** List ratings. **Access:** ADMIN. **Request:** Controller query parameters. **Response:** Rating response list. **Behavior:** Provides administrative access to rating records. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 58. `GET /api/admin/ratings/statistics`
**Purpose:** Rating statistics. **Access:** ADMIN. **Request:** None. **Response:** Rating statistics response. **Behavior:** Returns aggregated rating information. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 59. `GET /api/admin/cod-settlements/pending`
**Purpose:** Pending COD settlements. **Access:** ADMIN. **Request:** None. **Response:** AdminCodSettlementDto list. **Behavior:** Returns pending COD settlement records. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 60. `PATCH /api/admin/cod-settlements/{shipmentId}/settle`
**Purpose:** Settle COD. **Access:** ADMIN. **Request:** shipmentId and controller request parameters. **Response:** Settlement response. **Behavior:** Marks an eligible COD settlement as settled. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 61. `GET /api/admin/cod-settlements/report`
**Purpose:** COD settlement report. **Access:** ADMIN. **Request:** fromDate, toDate, deliveryAgentId. **Response:** CodSettlementReportDto. **Behavior:** Returns COD collection and settlement reporting. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 62. `GET /api/customer/notifications`
**Purpose:** List notifications. **Access:** CUSTOMER or ADMIN. **Request:** None. **Response:** NotificationResponseDto list. **Behavior:** Returns notifications for the authenticated recipient. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 63. `GET /api/customer/notifications/unread`
**Purpose:** List unread notifications. **Access:** CUSTOMER or ADMIN. **Request:** None. **Response:** NotificationResponseDto list. **Behavior:** Returns unread notifications for the authenticated recipient. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 64. `GET /api/customer/notifications/unread-count`
**Purpose:** Unread notification count. **Access:** CUSTOMER or ADMIN. **Request:** None. **Response:** long. **Behavior:** Returns the unread notification count. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 65. `PATCH /api/customer/notifications/{notificationId}/read`
**Purpose:** Mark notification read. **Access:** CUSTOMER or ADMIN. **Request:** notificationId. **Response:** NotificationResponseDto. **Behavior:** Marks one recipient-owned notification as read. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 66. `PATCH /api/customer/notifications/read-all`
**Purpose:** Mark all read. **Access:** CUSTOMER or ADMIN. **Request:** None. **Response:** count / service result. **Behavior:** Marks all unread notifications for the recipient as read. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.
### 67. `GET /api/admin/reports/{report}/export`
**Purpose:** Export CSV report. **Access:** ADMIN. **Request:** startDate, endDate, deliveryAgentId. **Response:** CSV attachment. **Behavior:** Downloads one of the supported administrative CSV reports. **Client guidance:** Send a bearer token when the route is protected, use the DTO that belongs to the controller method, and handle the returned HTTP status code. Do not assume that a successful frontend action is proof that the backend operation succeeded.

---
## 🔁 End-to-End Workflow Examples
### Customer Shipment Workflow
1. Register or log in as a customer.
2. Store the returned access token in the API client.
3. Request a price estimate.
4. Create a shipment using valid sender and receiver details.
5. Save the returned shipment ID and tracking number.
6. Retrieve the shipment by ID.
7. Retrieve tracking information by tracking number.
8. Retrieve tracking history.
9. Complete online payment or use the applicable COD workflow.
10. Monitor shipment status. 11. Retrieve invoice information. 12. After delivery, submit a rating. 13. Review notification records through the customer notification APIs.
### Administrator Workflow
1. Authenticate using an administrator account.
2. Create and configure hubs.
3. Associate hub operators with hubs.
4. Associate delivery agents with hubs.
5. Configure active pricing.
6. Search shipments using filters.
7. Assign or emergency-assign shipments when required.
8. Review dashboard analytics.
9. Review shipment analytics.
10. Review revenue and payment analytics. 11. Review date-wise trends. 12. Review pending COD settlements. 13. Settle eligible COD records. 14. Download CSV reports. 15. Review ratings and rating statistics.
### Hub Operator Workflow
1. Authenticate as a hub operator.
2. Confirm the operator is assigned to the correct hub.
3. Receive an incoming shipment.
4. Assign an eligible delivery agent.
5. Reassign if the operational situation requires it.
6. Dispatch the shipment.
7. Retry an eligible failed assignment when permitted.
8. Mark pickup from hub when that path is selected.
9. Toggle automatic assignment according to hub operations.
### Delivery Agent Workflow
1. Authenticate as a delivery agent.
2. Retrieve assigned shipments.
3. Accept or reject an assignment.
4. Mark pickup.
5. Mark in transit.
6. Mark out for delivery.
7. Verify delivery OTP and complete delivery.
8. If delivery fails, submit a failed-delivery request.
9. Review assigned COD shipments.
10. Record COD collection where applicable. 11. Review personal delivery statistics.

---
## 🧠 Operational State Separation
A logistics platform has multiple state dimensions.
### Shipment State
Describes the parcel's operational lifecycle. Examples include created, picked up, in transit, out for delivery, delivered, cancelled, failed delivery, and returned.
### Assignment State
Describes the relationship between a shipment and a delivery agent. Examples include assignment, acceptance, rejection, reassignment, and retry actions as represented by the assignment domain.
### Payment State
Describes the state of an online payment transaction. The payment domain uses payment and refund enums.
### COD Collection State
Describes whether the cash amount has been collected from the customer.
### COD Settlement State
Describes whether collected COD has been settled through the administrative workflow.
### Why These States Are Separate
A shipment may be in transit while its assignment is accepted. A shipment may be delivered while the COD settlement is still pending. An online payment may be paid while the shipment is still awaiting pickup. Separate state dimensions make these scenarios explicit and reportable.

---
## 📐 API Design Conventions
### HTTP Methods
- `GET` retrieves resources or reports.
- `POST` creates resources or initiates operations.
- `PUT` updates a resource representation.
- `PATCH` performs a partial update or explicit workflow action.
### Resource Identifiers
Shipment identifiers are used for private shipment operations. Tracking numbers are used for tracking lookup. Invoice identifiers and invoice numbers are supported by invoice retrieval. Payment identifiers are used by administrative refund operations.
### Query Parameters
Pagination uses `page` and `size`. Status filtering uses the shipment status enum. Administrative date filters use ISO date values. Report export accepts report-specific optional date and agent filters.
### Response DTOs
Controllers use DTOs to define response structures. Do not assume entity fields are exposed directly. Use the current DTO source to confirm exact response fields.
### Error Responses
The application centralizes exception handling through the global exception handler. Clients should display safe error messages and avoid exposing raw stack traces.

---
## 🧪 Release Verification Checklist
Before marking a release candidate ready, verify each area below.
### Build and Startup
- [ ] JDK 17 is selected.
- [ ] Maven build completes.
- [ ] MongoDB is reachable.
- [ ] Application starts on the configured port.
- [ ] Swagger UI loads.
- [ ] No missing required environment variables remain.
### Authentication
- [ ] Local registration works.
- [ ] Local login works.
- [ ] JWT-protected endpoints reject missing tokens.
- [ ] Expired or invalid tokens are rejected.
- [ ] Google OAuth callback is configured correctly.
### Authorization
- [ ] Customer cannot access another customer's private shipment.
- [ ] Non-admin cannot access admin endpoints.
- [ ] Hub operator cannot operate outside assigned hub.
- [ ] Delivery agent cannot operate on an unrelated assignment.
- [ ] Unauthorized requests return 401.
- [ ] Forbidden requests return 403.
### Shipment and Pricing
- [ ] Price estimate works.
- [ ] Shipment creation works.
- [ ] Shipment update follows allowed rules.
- [ ] Shipment cancellation follows allowed rules.
- [ ] Tracking lookup works.
- [ ] Tracking history works.
- [ ] Customer pagination works.
- [ ] Admin filtering works.
### Hub and Delivery
- [ ] Hub CRUD works.
- [ ] Hub deactivation works.
- [ ] Operator association works.
- [ ] Agent association works.
- [ ] Shipment receive and dispatch work.
- [ ] Assignment and reassignment work.
- [ ] Automatic assignment toggle works.
- [ ] Delivery-agent workflow works.
- [ ] OTP verification rejects invalid values.
- [ ] Failed delivery is recorded.
- [ ] Retry workflow follows business rules.
### Payments and COD
- [ ] Razorpay order creation works in test mode.
- [ ] Payment verification works.
- [ ] Webhook signature validation works.
- [ ] Refund workflow is tested in provider test mode.
- [ ] COD collection works.
- [ ] Pending settlement report works.
- [ ] COD settlement works.
### Business Features
- [ ] Invoice is generated and retrievable.
- [ ] Invoice number lookup works.
- [ ] Delivered shipment can be rated by its owner.
- [ ] Duplicate rating is rejected.
- [ ] Audit records are written for integrated operations.
- [ ] In-app notifications are created where events are wired.
- [ ] Read/unread notification APIs work.
### Analytics and Export
- [ ] Dashboard analytics return expected totals.
- [ ] Shipment analytics return expected rates.
- [ ] Revenue/payment analytics return expected values.
- [ ] Date-wise trends return expected daily rows.
- [ ] CSV dashboard export opens correctly.
- [ ] CSV shipment export opens correctly.
- [ ] CSV payment export opens correctly.
- [ ] CSV trend export opens correctly.
- [ ] CSV COD settlement export opens correctly.
### Remaining Release Work
- [ ] Real notification providers are integrated.
- [ ] Notification retries and failure handling are tested.
- [ ] Frontend is implemented.
- [ ] Frontend is connected to the production API URL.
- [ ] CORS allows only the intended frontend origin.
- [ ] Production secrets are configured securely.

---
## 📦 Repository Structure
The following is a package-level overview of the current backend source.
```text
logistics-platform/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/lovish/logistic/platform/
    │   │   ├── config/
    │   │   ├── controller/
    │   │   ├── dto/
    │   │   ├── entity/
    │   │   ├── enums/
    │   │   ├── exception/
    │   │   ├── mapper/
    │   │   ├── oauth/
    │   │   ├── repository/
    │   │   ├── security/
    │   │   ├── service/
    │   │   └── util/
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/lovish/logistic/platform/
```
### Package Responsibilities
`config` contains application configuration such as security, JWT, CORS, and Razorpay setup. `controller` contains REST endpoints grouped by business area and user role. `dto` contains request and response payload classes. `entity` contains MongoDB document models. `enums` contains domain status and type enumerations. `exception` contains custom exceptions and centralized exception handling. `mapper` contains entity/DTO mapping helpers. `oauth` contains Google OAuth2 success handling. `repository` contains Spring Data MongoDB repositories. `security` contains JWT request authentication support. `service` contains business logic and orchestration. `util` contains utility classes used by the application.

---
## 🌱 Future Engineering Improvements
The current milestone focuses on completing backend business workflows and then adding frontend and real notification delivery. After those deliverables, the following engineering improvements can be evaluated based on actual deployment needs.
### Reliability
- Add provider retry policies for external integrations.
- Add idempotency handling for payment and notification callbacks.
- Add scheduled cleanup for expired or obsolete records where appropriate.
- Add explicit transaction/consistency strategies for multi-document workflows.
- Add operational alerts for repeated failures.
### Observability
- Add structured logs with correlation identifiers.
- Add metrics for shipment throughput and delivery outcomes.
- Add provider latency and failure metrics.
- Add health checks for critical dependencies.
- Restrict sensitive actuator endpoints.
### Performance
- Review MongoDB indexes for actual query patterns.
- Add pagination to large result sets.
- Avoid loading unbounded history collections.
- Profile analytics aggregation queries.
- Cache only data with a clear invalidation strategy.
### Security
- Review token storage and refresh-token lifecycle.
- Add rate limits to sensitive public endpoints.
- Review password reset and account recovery workflows if introduced.
- Rotate external provider credentials.
- Conduct authorization tests for every role boundary.
### Scale
- Introduce asynchronous event delivery for notifications if volume requires it.
- Consider a message broker when event throughput or reliability requires it.
- Extract independently scalable services only when operational complexity justifies it.
- Keep domain contracts explicit to support future service boundaries.

---
## 🏁 Closing Note
This README documents the backend capabilities represented in the current project source and the project status described for this milestone. The backend is organized around secure shipment operations, role-specific workflows, financial handling, operational reporting, and maintainable service boundaries. The remaining delivery scope is intentionally limited to real external notification integration and frontend implementation. For exact request fields, response fields, validation annotations, and business-rule edge cases, refer to the Java DTO, controller, service, and entity implementations in the repository.
