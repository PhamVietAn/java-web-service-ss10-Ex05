package rikkei.edu.ex05.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import rikkei.edu.ex05.entity.Order;

@Service
public class InventoryService {

    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);

    public void reduceStock(Order order) {
        logger.info("Reducing inventory for orderCode={} amount={}", order.getOrderCode(), order.getTotalAmount());
        throw new RuntimeException("Inventory Update Failed");
    }
}