package com.CodingShuttle.Ayush.Module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Component
public class PaymentServices {
    public void pay()
    {
        System.out.println("paying..");
    }


    @PostConstruct
    public void beforeIntialize()
    {
        System.out.println("Before Paying");
    }
    @PreDestroy
    public void afterIntialize()
    {
        System.out.println("After Paying");
    }

}
