package com.pesexpo.orderservice.controller;

import com.pesexpo.orderservice.domain.dto.CreateOrder;
import com.pesexpo.orderservice.domain.dto.ResponseOrder;
import com.pesexpo.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@Valid @RequestBody CreateOrder createOrder) {
        log.info("Creating order for product: {}", createOrder.productUuid());
        orderService.createOrder(createOrder);
        log.debug("Order created successfully for product: {}", createOrder.productUuid());
        return ResponseEntity.status(HttpStatus.CREATED).body("Order created successfully");
    }

    @GetMapping
    public ResponseEntity<List<ResponseOrder>> findAll() {
        log.info("Fetching all orders");
        List<ResponseOrder> orders = orderService.findAll();
        log.debug("Found {} orders", orders.size());
        return ResponseEntity.ok(orders);
    }

    @GetMapping(path = "{uuid}")
    public ResponseEntity<ResponseOrder> findByUuid(@PathVariable String uuid) {
        log.info("Fetching order by uuid: {}", uuid);
        return ResponseEntity.ok(orderService.findByUuid(uuid));
    }

    @GetMapping(path = "product/{productUuid}")
    public ResponseEntity<List<ResponseOrder>> findByProductUuid(@PathVariable String productUuid) {
        log.info("Fetching orders for product: {}", productUuid);
        List<ResponseOrder> orders = orderService.findByProductUuid(productUuid);
        log.debug("Found {} orders for product: {}", orders.size(), productUuid);
        return ResponseEntity.ok(orders);
    }

    @DeleteMapping(path = "{uuid}")
    public ResponseEntity<String> deleteOrder(@PathVariable String uuid) {
        log.info("Deleting order: {}", uuid);
        orderService.deleteOrder(uuid);
        log.debug("Order deleted: {}", uuid);
        return ResponseEntity.ok("Order deleted successfully");
    }

}
