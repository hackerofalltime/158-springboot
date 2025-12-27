package com.examly.springapp.service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {
    
    private final PurchaseOrderItemRepo purchaseOrderItemRepo;
    
    public PurchaseOrderItemServiceImpl(PurchaseOrderItemRepo purchaseOrderItemRepo) {
        this.purchaseOrderItemRepo = purchaseOrderItemRepo;
    }
    
    @Override
    public PurchaseOrderItem savePurchaseOrderItem(PurchaseOrderItem purchaseOrderItem) {
        return purchaseOrderItemRepo.save(purchaseOrderItem);
    }
    
    @Override
    public List<PurchaseOrderItem> getAllPurchaseOrderItems() {
        return purchaseOrderItemRepo.findAll();
    }
    
    @Override
    public PurchaseOrderItem getPurchaseOrderItemById(Long id) {
        return purchaseOrderItemRepo.findById(id).orElse(null);
    }
    
    @Override
    public List<PurchaseOrderItem> getPurchaseOrderItemsByOrderId(Long orderId) {
        return purchaseOrderItemRepo.findByPurchaseOrderPurchaseOrderId(orderId);
    }
    
    @Override
    public PurchaseOrderItem updatePurchaseOrderItem(Long id, PurchaseOrderItem purchaseOrderItem) {
        purchaseOrderItem.setPurchaseOrderItemId(id);
        return purchaseOrderItemRepo.save(purchaseOrderItem);
    }
    
    @Override
    public void deletePurchaseOrderItem(Long id) {
        if (id != null) {
            purchaseOrderItemRepo.deleteById(id);
        }
    }
}