package com.interview.service.impl;

import com.interview.service.GreetingService;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class GreetingServiceImpl implements GreetingService {
    
    @Inject
    public GreetingServiceImpl() {}
    
    @Override
    public String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + name + "!";
    }
}
