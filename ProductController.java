package shopease.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import shopease.entity.Product;
import shopease.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping
    public List<Product> getProducts(){
        return repository.findAll();
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return repository.save(product);
    }
}