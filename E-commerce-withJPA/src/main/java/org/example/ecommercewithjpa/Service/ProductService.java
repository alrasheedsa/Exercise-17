package org.example.ecommercewithjpa.Service;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Model.ProductModel;
import org.example.ecommercewithjpa.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<ProductModel> getAllProducts() {
        return productRepository.findAll();
    }

    public void addProduct(ProductModel productModel) {
        productModel.setSalesCount(0);
        productRepository.save(productModel);
    }

    public Boolean updateProduct(Integer id, ProductModel productModel){
        ProductModel oldProduct = productRepository.getById(id);

        if(oldProduct == null){
            return false;
        }

        oldProduct.setName(productModel.getName());
        oldProduct.setPrice(productModel.getPrice());
        oldProduct.setCategoryId(productModel.getCategoryId());
        productRepository.save(oldProduct);
        return true;
    }

    public Boolean deleteProduct(Integer id){
        ProductModel target = productRepository.getById(id);

        if(target==null){
            return false;
        }
        productRepository.delete(target);
        return true;
    }

    // 3. MostExpensive
    public ProductModel mostExpensive() {
        List<ProductModel> products = productRepository.findAll();
        if (products.isEmpty())
            return null;

        ProductModel max = products.get(0);

        for (ProductModel p : products) {
            if (p.getPrice() > max.getPrice()) {
                max = p;
            }
        }return max;
    }

    // 4. Filter by Price
    public List<ProductModel> filter(Integer min, Integer max) {
        List<ProductModel> products = productRepository.findAll();
        List<ProductModel> list = new ArrayList<>();

        for (ProductModel p : products) {
            if (p.getPrice() >= min && p.getPrice() <= max) {
                list.add(p);
            }
        }return list;
    }
}
