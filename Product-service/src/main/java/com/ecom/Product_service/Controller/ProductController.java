package com.ecom.Product_service.Controller;

import com.ecom.Product_service.dto.ProductRequestDto;
import com.ecom.Product_service.dto.ProductResponseDto;
import com.ecom.Product_service.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/createProduct")
    public ProductResponseDto createProduct(@RequestBody ProductRequestDto productRequestDto){
        return productService.createProduct(productRequestDto);

    }

    @GetMapping("/{productId}")
    public  ProductResponseDto getProductById(@PathVariable String productId){
        return productService.getProductById(productId);
    }
    @GetMapping("/getAllProducts")
    public List<ProductResponseDto> getAllProducts(){
        return productService.getAllProducts();
    }

    @PatchMapping("/{productId}/stock")
    public ProductResponseDto updateStock(@PathVariable String productId,@RequestParam Integer stockQuantity){
       return productService.updateStock(productId, stockQuantity);
    }
}
