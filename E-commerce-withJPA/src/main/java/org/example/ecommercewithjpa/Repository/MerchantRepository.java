package org.example.ecommercewithjpa.Repository;

import org.example.ecommercewithjpa.Model.MerchantModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<MerchantModel, Integer> {
}
