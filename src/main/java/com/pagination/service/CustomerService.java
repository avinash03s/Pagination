package com.pagination.service;

import com.pagination.dto.CustomerResponseDTO;
import com.pagination.entity.Customer;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CustomerService {
    void save(Customer customer);

    void saveAll(List<Customer> students);

    Page<CustomerResponseDTO> pagination(int page, int size);

    void delete(Long id);

    void update(Long id, Customer customer);

    CustomerResponseDTO findById(Long id);

    List<CustomerResponseDTO> findAll();
}
