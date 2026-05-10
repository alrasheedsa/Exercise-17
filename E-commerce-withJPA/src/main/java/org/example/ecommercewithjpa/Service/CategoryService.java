package org.example.ecommercewithjpa.Service;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Model.CategoryModel;
import org.example.ecommercewithjpa.Repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryModel> getAllCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(CategoryModel categoryModel){
        categoryRepository.save(categoryModel);
    }

    public Boolean updateCategory(Integer id, CategoryModel categoryModel){
        CategoryModel oldCategory = categoryRepository.getById(id);

        if(oldCategory == null){
            return false;
        }

        oldCategory.setName(categoryModel.getName());

        categoryRepository.save(oldCategory);
        return true;
    }

    public Boolean deleteCategory(Integer id){
        CategoryModel target = categoryRepository.getById(id);

        if(target==null){
            return false;
        }
        categoryRepository.delete(target);
        return true;
    }
}
