package ec.edu.ups.est.practica.products.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.ups.est.practica.products.dto.OperationResponseDto;
import ec.edu.ups.est.practica.products.dto.ProductsResponseDto; // Importante: Plural
import ec.edu.ups.est.practica.products.dto.UpdatePriceDto;
import ec.edu.ups.est.practica.products.service.ProductService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<ProductsResponseDto> getAllProducts() {
        return ResponseEntity.ok(productService.getActiveProducts());
    }

    // 1. GET /api/products/active
    @GetMapping("/active")
    public ResponseEntity<ProductsResponseDto> getActiveProducts() { // Corregido: ProductsResponseDto
        return ResponseEntity.ok(productService.getActiveProducts());
    }

    // 2. GET /api/products/low-stock-expensive
    @GetMapping("/low-stock-expensive")
    public ResponseEntity<ProductsResponseDto> getLowStockExpensiveProducts() {
        return ResponseEntity.ok(productService.getLowStockExpensiveProducts());
    }

    // 3. GET /api/products/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<ProductsResponseDto> getActiveProductsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.getActiveProductsByCategory(category));
    }

    // 4. PATCH /api/products/{id}/deactivate
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<OperationResponseDto> deactivateProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.deactivateProduct(id));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<OperationResponseDto> activateProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.activateProduct(id));
    }
    
    @PatchMapping("/{id}/price")
    public ResponseEntity<OperationResponseDto> updateProductPrice(@PathVariable Long id, @Valid @RequestBody UpdatePriceDto dto) {
        return ResponseEntity.ok(productService.updateProductPrice(id, dto));
    }
}