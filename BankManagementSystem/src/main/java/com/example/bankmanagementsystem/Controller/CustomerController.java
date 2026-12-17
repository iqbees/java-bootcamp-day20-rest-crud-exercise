package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final List<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public List<Customer> getCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer) {
        customers.set(index, customer);
        return new ApiResponse("Customer updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PutMapping("/deposit-money/{index}/{amount}")
    public ApiResponse depositMoney(@PathVariable int index, @PathVariable double amount) {
        if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        }

        Customer customer = customers.get(index);

        customer.setBalance(customer.getBalance() + amount);

        return new ApiResponse("Money deposited successfully");
    }

    @PutMapping("/withdraw-money/{index}/{amount}")
    public ApiResponse withdrawMoney(@PathVariable int index, @PathVariable double amount) {
        if (amount <= 0) {
            return new ApiResponse("Invalid amount");
        }

        Customer customer = customers.get(index);

        if (amount > customer.getBalance()) {
            return new ApiResponse("Insufficient balance");
        }

        customer.setBalance(customer.getBalance() - amount);

        return new ApiResponse("Money withdrawn successfully");
    }
}