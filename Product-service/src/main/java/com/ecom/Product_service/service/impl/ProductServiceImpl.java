package com.ecom.Product_service.service.impl;

import com.ecom.Product_service.dto.ProductRequestDto;
import com.ecom.Product_service.dto.ProductResponseDto;
import com.ecom.Product_service.model.Category;
import com.ecom.Product_service.model.Product;
import com.ecom.Product_service.repository.CategoryRepository;
import com.ecom.Product_service.repository.ProductRepository;
import com.ecom.Product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
        Category category = categoryRepository.findById(productRequestDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product SaveProduct = new Product();
        SaveProduct.setName(productRequestDto.getName());
        SaveProduct.setDescription(productRequestDto.getDescription());
        SaveProduct.setPrice(productRequestDto.getPrice());
        SaveProduct.setStockQuantity(productRequestDto.getStockQuantity());
        SaveProduct.setCategory(category);
        Product save = productRepository.save(SaveProduct);
        return convertToDto(save);
    }


    ProductResponseDto convertToDto(Product product){
            ProductResponseDto productResponseDto = new ProductResponseDto();
            productResponseDto.setProductId(product.getProductId());
            productResponseDto.setName(product.getName());
            productResponseDto.setDescription(product.getDescription());
            productResponseDto.setPrice(product.getPrice());
            productResponseDto.setStockQuantity(product.getStockQuantity());
            productResponseDto.setInStock(product.getInStock());
            productResponseDto.setCategoryName(product.getCategory().getCategoryName());
            productResponseDto.setCategoryId(product.getCategory().getCategoryId());
            return productResponseDto;
        }
    @Override
    public ProductResponseDto getProductById(String productId) {
     Product product =productRepository.findById(productId).orElseThrow(() -> new RuntimeException("product Not Found"));
     return convertToDto(product);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll().stream().map(this::convertToDto).toList();
    }

    @Override
    public ProductResponseDto updateStock(String productId, Integer stockQuantity) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStockQuantity(stockQuantity);
        productRepository.save(product);
        return convertToDto(product);
    }
}

