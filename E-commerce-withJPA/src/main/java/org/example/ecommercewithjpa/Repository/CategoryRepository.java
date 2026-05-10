package org.example.ecommercewithjpa.Repository;
import org.example.ecommercewithjpa.Model.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryModel,Integer> {
}
