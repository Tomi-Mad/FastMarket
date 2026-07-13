package com.fastmarket.product_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String,Object>> manejarNoEncontrado(ProductNotFoundException ex){

        Map<String,Object> error=new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("estado",404);
        error.put("error","NOT FOUND");
        error.put("mensaje",ex.getMessage());

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> manejarValidaciones(MethodArgumentNotValidException ex){

        Map<String,Object> error=new HashMap<>();

        error.put("timestamp",LocalDateTime.now());
        error.put("estado",400);
        error.put("error","BAD REQUEST");
        error.put("mensaje",
                ex.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage());

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> manejarGeneral(Exception ex){

        Map<String,Object> error=new HashMap<>();

        error.put("timestamp",LocalDateTime.now());
        error.put("estado",500);
        error.put("error","INTERNAL SERVER ERROR");
        error.put("mensaje",ex.getMessage());

        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);

    }

}