package com.ecommerce.springboot.service;

import com.ecommerce.springboot.exceptions.CustomerExistsException;
import com.ecommerce.springboot.exceptions.CustomerNotFoundException;
import com.ecommerce.springboot.exceptions.InvalidCredentialsException;
import com.ecommerce.springboot.model.Customer;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class AuthServiceImpl  implements AuthService{

    private final CustomerService customerService;

    public AuthServiceImpl(CustomerService customerService) throws IOException {
        this.customerService = customerService;
    }

    //SIGNUP
    @Override
    public Customer signup(Customer customer) throws CustomerExistsException {

        if (customerService.exists(customer.getEmail())) {
            throw new CustomerExistsException(
                    "Customer already exists with email: " + customer.getEmail());
        }

        return customerService.save(customer);
    }


    @Override
    public Customer login(String email, String password) throws InvalidCredentialsException {
        return null;
    }

    @Override
    public Customer getCustomerByEmail(String email) throws CustomerNotFoundException {
        return null;
    }
}
