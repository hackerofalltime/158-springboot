package com.examly.springapp.controller;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService customerReturnService;

    public CustomerReturnController(CustomerReturnService customerReturnService) {
        this.customerReturnService = customerReturnService;
    }

    @PostMapping
    public ResponseEntity<CustomerReturn> addReturn(@RequestBody CustomerReturn customerReturn) {
        CustomerReturn savedReturn = customerReturnService.saveCustomerReturn(customerReturn);
        return new ResponseEntity<>(savedReturn, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllReturns() {
        List<CustomerReturn> returns = customerReturnService.getAllCustomerReturns();
        return ResponseEntity.ok(returns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerReturn> getReturnById(@PathVariable Long id) {
        CustomerReturn customerReturn = customerReturnService.getCustomerReturnById(id);
        if (customerReturn == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customerReturn);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerReturn> updateReturn(@PathVariable Long id, @RequestBody CustomerReturn customerReturn) {
        CustomerReturn existingReturn = customerReturnService.getCustomerReturnById(id);
        if (existingReturn == null) {
            return ResponseEntity.notFound().build();
        }
        CustomerReturn updatedReturn = customerReturnService.updateCustomerReturn(id, customerReturn);
        return ResponseEntity.ok(updatedReturn);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReturn(@PathVariable Long id) {
        CustomerReturn existingReturn = customerReturnService.getCustomerReturnById(id);
        if (existingReturn == null) {
            return ResponseEntity.notFound().build();
        }
        customerReturnService.deleteCustomerReturn(id);
        return ResponseEntity.noContent().build();
    }
}