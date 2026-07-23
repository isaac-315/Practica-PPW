package ec.edu.ups.est.practica.products.mapper;

import ec.edu.ups.est.practica.products.dto.ProductResponseDto;
import ec.edu.ups.est.practica.products.entity.ProductEntity;
import ec.edu.ups.est.practica.products.model.ProductModel;

public class ProductMapper {

    // 1. Entity -> DTO (Respuesta directa de API)
    public static ProductResponseDto toResponse(ProductEntity entity) {
        if (entity == null) return null;

        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCategory(entity.getCategory());
        dto.setPrice(entity.getPrice());
        dto.setStock(entity.getStock());
        // Recuerda: No seteamos 'active' porque la especificación del DTO lo omite
        return dto;
    }

    // 2. Entity -> Model (Si manejas lógica de negocio sobre el Model)
    public static ProductModel toModel(ProductEntity entity) {
        if (entity == null) return null;

        ProductModel model = new ProductModel();
        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setCategory(entity.getCategory());
        model.setPrice(entity.getPrice());
        model.setStock(entity.getStock());
        model.setActive(entity.getActive()); // "S" / "N"
        return model;
    }

    // 3. Model -> Entity (Para guardar o actualizar en la BD)
    public static ProductEntity toEntity(ProductModel model) {
        if (model == null) return null;

        ProductEntity entity = new ProductEntity();
        entity.setName(model.getName());
        entity.setCategory(model.getCategory());
        entity.setPrice(model.getPrice());
        entity.setStock(model.getStock());
        entity.setActive(model.getActive()); // "S" / "N"
        return entity;
    }
}