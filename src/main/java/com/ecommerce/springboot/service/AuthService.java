package com.ecommerce.springboot.service;

import com.ecommerce.springboot.exceptions.CustomerExistsException;
import com.ecommerce.springboot.exceptions.CustomerNotFoundException;
import com.ecommerce.springboot.exceptions.InvalidCredentialsException;
import com.ecommerce.springboot.model.Customer;

public interface AuthService {

    Customer signup(Customer customer) throws CustomerExistsException;

    Customer login(String email, String password) throws InvalidCredentialsException;

    Customer getCustomerByEmail(String email) throws CustomerNotFoundException;
}

