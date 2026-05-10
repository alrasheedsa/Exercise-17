package org.example.ecommercewithjpa.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Api.ApiResponse;
import org.example.ecommercewithjpa.Model.ProductModel;
import org.example.ecommercewithjpa.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get-all-products")
    public ResponseEntity<?> getAllProducts(){
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add-product")
    public ResponseEntity<?> addProduct(@RequestBody @Valid ProductModel productModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        productService.addProduct(productModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add new product"));
    }

    @PutMapping("/update-product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @RequestBody @Valid ProductModel productModel, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = productService.updateProduct(id, productModel);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update product"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find product"));
    }

    @DeleteMapping("/delete-product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){
        boolean isDeleted = productService.deleteProduct(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete product"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find product"));
    }

    // Extra
    @GetMapping("/most-expensive")
    public ResponseEntity<?> getMostExpensive(){
        ProductModel product = productService.mostExpensive();
        if(product == null){
            return ResponseEntity.status(400).body(new ApiResponse("No products available"));
        }return ResponseEntity.status(200).body(product);
    }

    @GetMapping("/filter/{min}/{max}")
    public ResponseEntity<?> filterByPrice(@PathVariable Integer min, @PathVariable Integer max){
        if(min > max){
            return ResponseEntity.status(400).body(new ApiResponse("Min price must be less than or equal max price"));
        }return ResponseEntity.status(200).body(productService.filter(min, max));
    }
}
