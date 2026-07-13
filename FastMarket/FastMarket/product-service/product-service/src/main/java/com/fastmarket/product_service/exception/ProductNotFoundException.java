package com.fastmarket.product_service.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String mensaje) {
        super(mensaje);
    }

}