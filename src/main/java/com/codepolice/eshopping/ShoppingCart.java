package com.codepolice.eshopping;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
@Scope("prototype")
public class ShoppingCart {
    public List<String> items =  new ArrayList<>();
}
