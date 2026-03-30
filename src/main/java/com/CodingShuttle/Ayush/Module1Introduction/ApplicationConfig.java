package com.CodingShuttle.Ayush.Module1Introduction;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ApplicationConfig {

    @Bean
    @Scope
    public PaymentServices paymentServices() {
        //Can Adjust more Logic
        return new PaymentServices(); //Constructor
    }

}
