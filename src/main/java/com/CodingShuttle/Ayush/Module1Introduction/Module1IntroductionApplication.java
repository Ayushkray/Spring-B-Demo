package com.CodingShuttle.Ayush.Module1Introduction;
import java.util.Map;

import com.CodingShuttle.Ayush.Module1Introduction.impl.EmailNotificationService;
import com.CodingShuttle.Ayush.Module1Introduction.impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//    @Autowired
//    final NotificationService notificationServiceObj;
//
//    public Module1IntroductionApplication( NotificationService notificationServiceObj) {
//        this.notificationServiceObj = notificationServiceObj;  //Constructor DI Enjec // Preffred
//
//    }
    @Autowired
    Map<String, NotificationService> notificationServiceMAP = new HashMap<>();

    public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

//        notificationServiceObj.send("hello");

        for(var notificationService: notificationServiceMAP.entrySet()){
            System.out.println(notificationService.getKey());
            notificationService.getValue().send("hello");
        }
    }
}
