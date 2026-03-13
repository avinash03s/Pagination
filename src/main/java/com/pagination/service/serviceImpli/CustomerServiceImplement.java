package com.pagination.service.serviceImpli;

import com.pagination.dto.CustomerResponseDTO;
import com.pagination.entity.Customer;
import com.pagination.exception.CustomerNotFound;
import com.pagination.repository.CustomerRepository;
import com.pagination.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImplement implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    @Override
    public void saveAll(List<Customer> customerList) {
        customerRepository.saveAll(customerList);
    }

    @Override
    public Page<CustomerResponseDTO> pagination(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Customer> allCustomer = customerRepository.findAll(pageRequest);
        return allCustomer.map(this::convertEntityToDto);
    }

    @Override
    public void delete(Long id) {
        customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFound("Customer Not Found"));
        customerRepository.deleteById(id);
    }

    @Override
    public void update(Long id, Customer customer) {
        Customer exitingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFound("Customer Not Found"));
        exitingCustomer.setName(customer.getName());
        exitingCustomer.setEmail(customer.getEmail());
        exitingCustomer.setPhoneNo(customer.getPhoneNo());
        exitingCustomer.setPassword(customer.getPassword());
        exitingCustomer.setCity(customer.getCity());
        customerRepository.save(exitingCustomer);
    }

    @Override
    public CustomerResponseDTO findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFound("Customer Not Found"));
          CustomerResponseDTO dto = new CustomerResponseDTO();
          dto.setId(customer.getId());
          dto.setName(customer.getName());
          dto.setEmail(customer.getEmail());
          dto.setPhoneNo(customer.getPhoneNo());
          dto.setCity(customer.getCity());
        return dto;
    }

    @Override
    public List<CustomerResponseDTO> findAll() {
        List<Customer> findAll = customerRepository.findAll();
        return findAll.stream()
                .map(x -> new CustomerResponseDTO(
                        x.getId(),
                        x.getName(),
                        x.getPhoneNo(),
                        x.getEmail(),
                        x.getCity()
                )).toList();
    }

    private CustomerResponseDTO convertEntityToDto(Customer customer) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhoneNo(customer.getPhoneNo());
        dto.setCity(customer.getCity());
        return dto;
    }
}
