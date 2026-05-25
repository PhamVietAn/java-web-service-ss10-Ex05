package rikkei.edu.ex05.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import rikkei.edu.ex05.entity.Order;

@Service
public class PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(Order order) {
        logger.info("Processing payment for orderCode={} amount={}", order.getOrderCode(), order.getTotalAmount());

        if (order.getTotalAmount() == null || order.getTotalAmount() <= 0) {
            throw new IllegalArgumentException("Invalid payment amount");
        }
    }
}