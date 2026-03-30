package com.CodingShuttle.Ayush.Module1Introduction.impl;

import com.CodingShuttle.Ayush.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("EmailNotify")
//@ConditionalOnProperty(name = "notification.type", havingValue = "email", matchIfMissing = true)
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Email sending..."+" "+ message);
    }
}
