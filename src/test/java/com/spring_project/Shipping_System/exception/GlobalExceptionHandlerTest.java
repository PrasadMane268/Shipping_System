package com.spring_project.Shipping_System.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GlobalExceptionHandlerTest {


    private final GlobalExceptionHandler globalExceptionHandlerTest=new GlobalExceptionHandler();

    @Test
    public void testHandleRuntimeException()
    {
        RuntimeException ex=new RuntimeException("Test runtime error");
        ResponseEntity<ErrorResponse> response=globalExceptionHandlerTest.handleRuntimeException(ex);
        assertEquals(500,response.getStatusCode().value());
        assertEquals("Runtime Error",response.getBody().getError());
        assertEquals("Test runtime error",response.getBody().getDetails());
    }
    @Test
    public void handleException()
    {
        Exception ex=new Exception("Generic error");
        ResponseEntity<ErrorResponse> response=globalExceptionHandlerTest.handleException(ex);
        assertEquals(500,response.getStatusCode().value());
        assertEquals("Unexpected Error",response.getBody().getError());
        assertEquals("Generic error",response.getBody().getDetails());
    }



}
