package ec.edu.ups.est.practica.products.service;

import java.util.List;

import org.springframework.stereotype.Service;

// Imports de tus excepciones domain
import ec.edu.ups.est.practica.core.exceptions.domain.BadRequestException; // o ConflictException según prefieras
import ec.edu.ups.est.practica.core.exceptions.domain.ConflictException;
import ec.edu.ups.est.practica.core.exceptions.domain.NotFoundException;

import ec.edu.ups.est.practica.products.dto.OperationResponseDto;
import ec.edu.ups.est.practica.products.dto.ProductResponseDto;
import ec.edu.ups.est.practica.products.dto.ProductsResponseDto;
import ec.edu.ups.est.practica.products.dto.UpdatePriceDto;
import ec.edu.ups.est.practica.products.entity.ProductEntity;
import ec.edu.ups.est.practica.products.mapper.ProductMapper;
import ec.edu.ups.est.practica.products.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductsResponseDto getActiveProducts() {
        List<ProductResponseDto> data = productRepository.findByActive("S")
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(data.size(), data);
    }

    @Override
    public ProductsResponseDto getLowStockExpensiveProducts() {
        List<ProductResponseDto> data = productRepository.findLowStockExpensive()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(data.size(), data);
    }

    @Override
    public ProductsResponseDto getActiveProductsByCategory(String category) {
        List<ProductResponseDto> data = productRepository.findByActiveAndCategoryIgnoreCase("S", category)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return new ProductsResponseDto(data.size(), data);
    }

    @Override
    public OperationResponseDto updateProductPrice(Long id, UpdatePriceDto dto) {
        // 1. Si no existe -> Lanza tu NotFoundException
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        // 2. Si ya está desactivado -> Lanza tu ConflictException (o
        // BadRequestException)
        if (dto.getPrice().equals(product.getPrice())) {
            throw new ConflictException("The new price must be different from the current price");
        }

        // 3. Desactivar y guardar
        product.setPrice(dto.getPrice());
        productRepository.save(product);

        return new OperationResponseDto("Product price updated successfully");
    }

    @Override
    public OperationResponseDto deactivateProduct(Long id) {
        // 1. Si no existe -> Lanza tu NotFoundException
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));

        // 2. Si ya está desactivado -> Lanza tu ConflictException (o
        // BadRequestException)
        if ("N".equalsIgnoreCase(product.getActive())) {
            throw new ConflictException("Product is already deactivated");
        }

        // 3. Desactivar y guardar
        product.setActive("N");
        productRepository.save(product);

        return new OperationResponseDto("Product deactivated successfully");
    }

    @Override
    public OperationResponseDto activateProduct(Long id) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
        if ("S".equalsIgnoreCase(product.getActive())) {
            throw new ConflictException("Product is already activated");
        }

        product.setActive("S");
        productRepository.save(product);

        return new OperationResponseDto("Product activated succesfully");
    }
}