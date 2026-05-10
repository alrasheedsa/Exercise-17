package org.example.ecommercewithjpa.Repository;
import org.example.ecommercewithjpa.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel,Integer> {
}
