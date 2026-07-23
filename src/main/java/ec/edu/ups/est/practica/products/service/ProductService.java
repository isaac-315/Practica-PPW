package ec.edu.ups.est.practica.products.service;

import ec.edu.ups.est.practica.products.dto.OperationResponseDto;
import ec.edu.ups.est.practica.products.dto.ProductsResponseDto;
import ec.edu.ups.est.practica.products.dto.UpdatePriceDto;


public interface ProductService {
    ProductsResponseDto getActiveProducts();
    ProductsResponseDto getLowStockExpensiveProducts();
    ProductsResponseDto getActiveProductsByCategory(String category);
    OperationResponseDto updateProductPrice(Long id, UpdatePriceDto dto);
    OperationResponseDto deactivateProduct(Long id);
    OperationResponseDto activateProduct(Long id);
}
