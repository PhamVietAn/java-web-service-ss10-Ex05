package rikkei.edu.ex05.service;

import org.slf4j.MDC;
import org.springframework.stereotype.Service;

import rikkei.edu.ex05.dto.OrderDTO;
import rikkei.edu.ex05.entity.Order;
import rikkei.edu.ex05.repository.OrderRepository;

@Service
public class OrderService {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_SUCCESS = "SUCCESS";

    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public OrderService(OrderRepository orderRepository,
                        PaymentService paymentService,
                        InventoryService inventoryService) {
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public OrderDTO checkout(OrderDTO request) {
        Order order = new Order();
        order.setOrderCode(request.getOrderCode());
        order.setTotalAmount(request.getAmount());
        order.setStatus(STATUS_PENDING);

        Order savedOrder = orderRepository.save(order);

        paymentService.processPayment(savedOrder);
        inventoryService.reduceStock(savedOrder);

        savedOrder.setStatus(STATUS_SUCCESS);
        Order completedOrder = orderRepository.save(savedOrder);

        return toDto(completedOrder);
    }

    private OrderDTO toDto(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderCode(order.getOrderCode());
        dto.setAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setRequestId(MDC.get("requestId"));
        dto.setMessage("Order processed successfully");
        return dto;
    }
}