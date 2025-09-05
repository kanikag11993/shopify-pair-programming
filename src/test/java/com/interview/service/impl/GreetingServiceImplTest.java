package com.interview.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GreetingServiceImplTest {
    
    private GreetingServiceImpl greetingService;
    
    @BeforeEach
    void setUp() {
        greetingService = new GreetingServiceImpl();
    }
    
    @Test
    void testGreetWithValidName() {
        String result = greetingService.greet("Alice");
        assertEquals("Hello, Alice!", result);
    }
    
    @Test
    void testGreetWithNullName() {
        String result = greetingService.greet(null);
        assertEquals("Hello, World!", result);
    }
    
    @Test
    void testGreetWithEmptyName() {
        String result = greetingService.greet("");
        assertEquals("Hello, World!", result);
    }
}
