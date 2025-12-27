package com.examly.springapp.service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {
    
    private final CustomerReturnRepo customerReturnRepo;
    
    public CustomerReturnServiceImpl(CustomerReturnRepo customerReturnRepo) {
        this.customerReturnRepo = customerReturnRepo;
    }
    
    @Override
    public CustomerReturn saveCustomerReturn(CustomerReturn customerReturn) {
        return customerReturnRepo.save(customerReturn);
    }
    
    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return customerReturnRepo.findAll();
    }
    
    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        if (id == null) {
            return null;
        }
        return customerReturnRepo.findById(id).orElse(null);
    }
    
    @Override
    public CustomerReturn updateCustomerReturn(Long id, CustomerReturn customerReturn) {
        customerReturn.setCustomerReturnId(id);
        return customerReturnRepo.save(customerReturn);
    }
    
    @Override
    public void deleteCustomerReturn(Long id) {
        if (id != null) {
            customerReturnRepo.deleteById(id);
        }
    }
}