package com.codepolice.eshopping.controller;
import com.codepolice.eshopping.ShoppingCart;
import com.codepolice.eshopping.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private ApplicationContext context;

    private final PaymentService paymentService;

    @Autowired
    public OrderController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String productName) {
        ShoppingCart cart = context.getBean(ShoppingCart.class);
        cart.items.add(productName);
        return "Sebete elave edildi: " + productName + " | Sebet: " + cart.items;
    }
}
