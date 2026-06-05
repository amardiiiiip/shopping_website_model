package shopease.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import shopease.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}