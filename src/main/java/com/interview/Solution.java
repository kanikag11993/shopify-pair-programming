package com.interview;

import com.interview.config.DaggerAppComponent;
import com.interview.service.GreetingService;

import javax.inject.Inject;

public class Solution {
    
    private final GreetingService greetingService;
    
    @Inject
    public Solution(GreetingService greetingService) {
        this.greetingService = greetingService;
    }
    
    public String solve(String input) {
        return greetingService.greet(input);
    }
    
    public static void main(String[] args) {
        Solution solution = DaggerAppComponent.create().solution();
        
        // Test cases
        System.out.println("Test 1: " + solution.solve("Shopify"));
        System.out.println("Test 2: " + solution.solve(""));
        System.out.println("Test 3: " + solution.solve(null));
        System.out.println("Test 4: " + solution.solve("World"));
    }
}
