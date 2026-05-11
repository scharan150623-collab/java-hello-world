package com.example.bookcart.exception;

public class InvalidQuantityException extends RuntimeException {

    public InvalidQuantityException(Integer quantity) {
        super("Quantity must be at least 1. Provided quantity: " + quantity);
    }
}
