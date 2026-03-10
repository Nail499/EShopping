package com.codepolice.eshopping.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @PostConstruct
    public void init(){
        System.out.println("Bank sistemi ile elaqe quruldu");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("Bank sistemi ile elaqe kesildi");
    }
}
