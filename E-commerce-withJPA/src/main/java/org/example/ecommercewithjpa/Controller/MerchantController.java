package org.example.ecommercewithjpa.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Api.ApiResponse;
import org.example.ecommercewithjpa.Model.MerchantModel;
import org.example.ecommercewithjpa.Service.MerchantService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/get-merchant")
    public ResponseEntity<?> getAllMerchant(){
        return ResponseEntity.status(200).body(merchantService.getAllMerchants());
    }

    @PostMapping("/add-merchant")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid MerchantModel merchantModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        merchantService.addMerchant(merchantModel);
        return ResponseEntity.status(200).body(new ApiResponse("Success add new merchant"));
    }

    @PutMapping("/update-merchant/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable Integer id, @RequestBody @Valid MerchantModel merchantModel, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = merchantService.updateMerchant(id ,merchantModel);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update merchant"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find merchant"));
    }

    @DeleteMapping("/delete-merchant/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id){
        boolean isDeleted = merchantService.deleteMerchant(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete merchant"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find merchant"));
    }
}
