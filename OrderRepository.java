package shopease.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import shopease.entity.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserEmail(String userEmail);
}