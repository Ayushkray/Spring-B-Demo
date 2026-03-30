package com.CodingShuttle.Ayush.Module1Introduction.impl;

import com.CodingShuttle.Ayush.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@Qualifier("SmsNotify")
//@ConditionalOnProperty(name = "notification.type", havingValue = "sms")
    public class SmsNotificationService implements NotificationService {
        @Override
        public void send(String message) {
            System.out.println("SMS sending..."+"  "+ message);
        }
    }


