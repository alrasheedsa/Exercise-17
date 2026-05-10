package org.example.ecommercewithjpa.Service;

import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Model.MerchantStockModel;
import org.example.ecommercewithjpa.Model.ProductModel;
import org.example.ecommercewithjpa.Model.UserModel;
import org.example.ecommercewithjpa.Repository.MerchantStockRepository;
import org.example.ecommercewithjpa.Repository.ProductRepository;
import org.example.ecommercewithjpa.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MerchantStockRepository merchantStockRepository;

    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(UserModel userModel) {
        userRepository.save(userModel);
    }

    public Boolean updateUser(Integer id, UserModel userModel) {
        UserModel oldUser = userRepository.getById(id);

        if (oldUser == null) {
            return false;
        }

        oldUser.setUsername(userModel.getUsername());
        oldUser.setPassword(userModel.getPassword());
        oldUser.setEmail(userModel.getEmail());
        oldUser.setRole(userModel.getRole());
        oldUser.setBalance(userModel.getBalance());

        userRepository.save(oldUser);
        return true;
    }

    public Boolean deleteUser(Integer id) {
        UserModel target = userRepository.getById(id);

        if (target == null) {
            return false;
        }
        userRepository.delete(target);
        return true;
    }

    // Extra

        public Boolean buyProduct(Integer userId, Integer productId, Integer merchantId) {

        List<UserModel> users = userRepository.findAll();
        List<ProductModel> products = productRepository.findAll();
        List<MerchantStockModel> stocks = merchantStockRepository.findAll();

        UserModel user = null;
        ProductModel product = null;

        MerchantStockModel stock = null;

        for (UserModel u:users) {
            if (u.getId().equals(userId))
                user = u;
        }

        for (ProductModel p:products) {
            if (p.getId().equals(productId))
                   product = p;
        }

        for (MerchantStockModel s : stocks) {
            if (s.getProductId().equals(productId) && s.getMerchantId().equals(merchantId)) {
                stock = s;
            }
        }

        if (user == null || product == null || stock == null)
            return false;

        if (stock.getStock() <= 0)
            return false;

        if (user.getBalance() < product.getPrice())
            return false;

        stock.setStock(stock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());
        product.setSalesCount(product.getSalesCount() + 1);

        merchantStockRepository.save(stock);
        userRepository.save(user);
        productRepository.save(product);

        return true;
    }

    // 5. Add Balance
    public Boolean addBalance(Integer id, Integer amount) {
        List<UserModel> users = userRepository.findAll();
        for (UserModel u:users) {
            if (u.getId().equals(id)) {
                u.setBalance(u.getBalance() + amount);
                userRepository.save(u);
                return true;
            }
        }return false;
    }
}
