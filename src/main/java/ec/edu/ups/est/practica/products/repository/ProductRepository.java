package ec.edu.ups.est.practica.products.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ec.edu.ups.est.practica.products.entity.ProductEntity;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    // Recibe "S" como String
    List<ProductEntity> findByActive(String active);

    // Consulta JPQL con "S" explícito
    @Query("SELECT p FROM ProductEntity p WHERE p.active = 'S' AND p.price > 500 AND p.stock < 10")
    List<ProductEntity> findLowStockExpensive();

    // Recibe "S" como String para el filtro de activos
    List<ProductEntity> findByActiveAndCategoryIgnoreCase(String active, String category);
}