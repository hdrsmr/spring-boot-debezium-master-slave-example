package com.youtube.javapuzzle.service;

import com.youtube.javapuzzle.entity.Customer;
import com.youtube.javapuzzle.repository.CustomerRepository;
import io.debezium.data.Envelope;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Log4j2
@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public void replicateData(Map<String, Object> customerData, Envelope.Operation operation) {
        final Customer customer = mapToCustomer(customerData);
        if (Envelope.Operation.DELETE == operation) {
            log.info("delete the record ==> {} ", customer.getId());
            customerRepository.deleteById(customer.getId());
        } else {
            log.info("inserting the record ==> {} ", customer);
            customerRepository.save(customer);
        }
    }

    public static Customer mapToCustomer(Map<String, Object> map) {
        Customer customer = new Customer();

        if (map.containsKey("id") && map.get("id") instanceof Number) {
            customer.setId(((Number) map.get("id")).longValue());
        }

        if (map.containsKey("full_name") && map.get("full_name") instanceof String) {
            customer.setFullName((String) map.get("full_name"));
        }

        if (map.containsKey("email") && map.get("email") instanceof String) {
            customer.setEmail((String) map.get("email"));
        }

        return customer;
    }
}
