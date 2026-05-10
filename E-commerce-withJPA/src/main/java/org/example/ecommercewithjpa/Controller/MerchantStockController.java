package org.example.ecommercewithjpa.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Api.ApiResponse;
import org.example.ecommercewithjpa.Model.MerchantStockModel;
import org.example.ecommercewithjpa.Service.MerchantStockService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant-stock")
public class MerchantStockController {
    private final MerchantStockService stockService;

    @GetMapping("/get-merchant-stock")
    public ResponseEntity<?> getAllMerchantStock(){
        return ResponseEntity.status(200).body(stockService.getAllMerchantStock());
    }

    @PostMapping("/add-new-merchant-stock")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStockModel stockModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        stockService.addMerchantStock(stockModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add Merchant Stock"));
    }

    @PutMapping("/update-merchant-stock/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable Integer id, @RequestBody @Valid MerchantStockModel stockModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = stockService.updateMerchantStock(id, stockModel);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update Merchant Stock"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find Merchant Stock"));
    }

    @DeleteMapping("/delete-merchant-stock/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable Integer id){
        boolean isDeleted = stockService.deleteMerchantStock(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete Merchant Stock"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find Merchant Stock"));
    }

    // Extra
    @PutMapping("/add/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable Integer productId, @PathVariable Integer merchantId, @PathVariable Integer amount){
        boolean isAdded = stockService.addStock(productId, merchantId, amount);
        if(isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("Stock added"));
        }return ResponseEntity.status(400).body(new ApiResponse("Not found"));
    }

    @GetMapping("/low/{limit}")
    public ResponseEntity<?> lowStock(@PathVariable Integer limit){
        return ResponseEntity.status(200).body(stockService.lowStock(limit));
    }

    @GetMapping("/merchant-products/{merchantId}")
    public ResponseEntity<?> merchantProducts(@PathVariable Integer merchantId){
        return ResponseEntity.status(200).body(stockService.merchantProducts(merchantId));
    }
}
