package com.lovish.logistic.platform.util;



import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.lovish.logistic.platform.enums.NotificationType;
import com.lovish.logistic.platform.service.NotificationService;

@Component
@Profile("notification-test")
public class NotificationTestRunner implements CommandLineRunner {

    private final NotificationService notificationService;

    public NotificationTestRunner(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void run(String... args) {
        notificationService.createNotification(
            "6ad36abd5335d948591b7f9f",
            "Shipment picked up",
            "Your shipment has been picked up and is on its way.",
            NotificationType.SHIPMENT_STATUS_UPDATED,
            null,
            null
        );
    }
}
