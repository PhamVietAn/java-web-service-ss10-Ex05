package rikkei.edu.ex05.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import rikkei.edu.ex05.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderCode(String orderCode);
}