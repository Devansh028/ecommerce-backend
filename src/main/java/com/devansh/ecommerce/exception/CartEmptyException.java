package com.devansh.ecommerce.exception;

public class CartEmptyException extends  RuntimeException {
    public CartEmptyException(String message){
        super(message);
    }
}
