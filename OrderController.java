package shopease.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import shopease.entity.Order;
import shopease.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderRepository repository;

    @PostMapping
    public Order placeOrder(@RequestBody Order order){

        order.setOrderDate(LocalDateTime.now());

        return repository.save(order);
    }

    @GetMapping("/{email}")
    public List<Order> getOrders(@PathVariable String email){

        return repository.findByUserEmail(email);
    }
}