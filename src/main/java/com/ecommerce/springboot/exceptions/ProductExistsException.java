package com.ecommerce.springboot.exceptions;

public class ProductExistsException extends RuntimeException {
    public ProductExistsException(String msg) {
        super(msg);
    }

}
