package com.udacity.jdnd.critter.service;

import com.udacity.jdnd.critter.exception.ResourceNotFoundException;
import com.udacity.jdnd.critter.model.entity.Customer;
import com.udacity.jdnd.critter.model.repository.CustomerRepository;
import com.udacity.jdnd.critter.model.repository.PetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PetRepository petRepository;

    public Customer findById(long customerId) {
        return customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found for given ID : " + customerId));
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

}
