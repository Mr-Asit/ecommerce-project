package com.ecom.Product_service.Controller;

import com.ecom.Product_service.dto.CategoryRequestDto;
import com.ecom.Product_service.dto.CategoryResponseDto;
import com.ecom.Product_service.dto.CategoryWithProductsResponseDto;
import com.ecom.Product_service.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")

public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponseDto createCategory(@RequestBody CategoryRequestDto categoryRequestDto){
       return categoryService.createCategory(categoryRequestDto);
    }
    @GetMapping
    public List<CategoryResponseDto> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/{categoryId}/products")
    public ResponseEntity<CategoryWithProductsResponseDto> getCategoryWithProducts(@PathVariable String categoryId) {
        CategoryWithProductsResponseDto response = categoryService.getCategoryWithProducts(categoryId);
        return ResponseEntity.ok(response);
    }
}
