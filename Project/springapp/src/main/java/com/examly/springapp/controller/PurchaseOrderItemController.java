package com.examly.springapp.controller;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {

    private final PurchaseOrderItemService purchaseOrderItemService;

    public PurchaseOrderItemController(PurchaseOrderItemService purchaseOrderItemService) {
        this.purchaseOrderItemService = purchaseOrderItemService;
    }

    @PostMapping
    public ResponseEntity<PurchaseOrderItem> addItem(@RequestBody PurchaseOrderItem item) {
        PurchaseOrderItem savedItem = purchaseOrderItemService.savePurchaseOrderItem(item);
        return new ResponseEntity<>(savedItem, HttpStatus.CREATED);
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getItemsByOrderId(@PathVariable Long id) {
        List<PurchaseOrderItem> items = purchaseOrderItemService.getPurchaseOrderItemsByOrderId(id);
        return ResponseEntity.ok(items);
    }
}