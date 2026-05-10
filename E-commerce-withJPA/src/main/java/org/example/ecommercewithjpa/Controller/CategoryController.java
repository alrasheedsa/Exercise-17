package org.example.ecommercewithjpa.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Api.ApiResponse;
import org.example.ecommercewithjpa.Model.CategoryModel;
import org.example.ecommercewithjpa.Service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get-all-categories")
    public ResponseEntity<?> getAllCategories(){
        return ResponseEntity.status(200).body(categoryService.getAllCategories());
    }

    @PostMapping("/add-new-category")
    public ResponseEntity<?> addCategory(@RequestBody @Valid CategoryModel category, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("Success add new category"));
    }

    @PutMapping("/update-category/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @RequestBody @Valid CategoryModel category, Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getAllErrors().get(0).getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean isUpdated = categoryService.updateCategory(id, category);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Success update category"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find Category"));
    }

    @DeleteMapping("/delete-category/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        boolean isDeleted = categoryService.deleteCategory(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Success delete category"));
        }return ResponseEntity.status(400).body(new ApiResponse("Can't find category"));
    }
}
