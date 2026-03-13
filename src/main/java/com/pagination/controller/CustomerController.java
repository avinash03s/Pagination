package com.pagination.controller;

import com.pagination.dto.CustomerResponseDTO;
import com.pagination.entity.Customer;
import com.pagination.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/pagination")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    //save one customer
    @PostMapping("/customer")
    public ResponseEntity<?> saveCustomer(Customer customer) {
        customerService.save(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body("New Customer Save Successfully..!");
    }

    //save List Of customer
    @PostMapping("/savaAllCustomer/batch")
    public ResponseEntity<?> saveAllCustomer(List<Customer> customerList) {
        customerService.saveAll(customerList);
        return ResponseEntity.status(HttpStatus.CREATED).body("All Customer Save Successfully");
    }

    //pagination method get All Customer Data
    @GetMapping("/customer/page")
    public ResponseEntity<?> getAllCustomer(@RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "7") int size) {
        Page<CustomerResponseDTO> pagination = customerService.pagination(page, size);
        return ResponseEntity.ok(pagination);
    }

    //update customer
    @PutMapping("/customer/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id,
                                            @RequestBody Customer customer) {
        customerService.update(id, customer);
        return ResponseEntity.status(HttpStatus.CREATED).body("Customer Data Update Successfully");
    }

    //delete customer
    @DeleteMapping("/customer/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        if (id < 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please Enter valid Id");
        }
        customerService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Customer Delete Successfully");
    }

    //get All customer
    @GetMapping("/customer")
    public ResponseEntity<?> getAllCustomer() {
        List<CustomerResponseDTO> findAll = customerService.findAll();
        return ResponseEntity.ok(findAll);
    }

    //find customer by ID
    @GetMapping("/customer/{id}")
    public ResponseEntity<CustomerResponseDTO> findCustomerById(@PathVariable Long id){
        CustomerResponseDTO findById = customerService.findById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(findById);
    }
}
