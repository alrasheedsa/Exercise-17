package org.example.ecommercewithjpa.Repository;
import org.example.ecommercewithjpa.Model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductModel, Integer> {
}
