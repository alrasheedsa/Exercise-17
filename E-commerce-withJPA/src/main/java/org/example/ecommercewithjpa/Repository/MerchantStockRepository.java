package org.example.ecommercewithjpa.Repository;
import org.example.ecommercewithjpa.Model.MerchantStockModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantStockRepository extends JpaRepository<MerchantStockModel, Integer> {
}
