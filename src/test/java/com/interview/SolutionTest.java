package com.interview;

import com.interview.config.DaggerAppComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {
    
    private Solution solution;
    
    @BeforeEach
    void setUp() {
        solution = DaggerAppComponent.create().solution();
    }
    
    @Test
    void testSolveWithValidName() {
        String result = solution.solve("Shopify");
        assertEquals("Hello, Shopify!", result);
    }
    
    @Test
    void testSolveWithEmptyString() {
        String result = solution.solve("");
        assertEquals("Hello, World!", result);
    }
    
    @Test
    void testSolveWithNull() {
        String result = solution.solve(null);
        assertEquals("Hello, World!", result);
    }
    
    @Test
    void testSolveWithWhitespace() {
        String result = solution.solve("   ");
        assertEquals("Hello, World!", result);
    }
    
    @Test
    void testSolveWithMultipleWords() {
        String result = solution.solve("John Doe");
        assertEquals("Hello, John Doe!", result);
    }
}
