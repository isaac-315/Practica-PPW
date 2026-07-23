package ec.edu.ups.est.practica.products.dto;

import java.util.List;

public class ProductsResponseDto {
    private Integer size;
    private List<ProductResponseDto> data;
    
    public ProductsResponseDto() {
    }

    public ProductsResponseDto(Integer size, List<ProductResponseDto> data) {
        this.size = size;
        this.data = data;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public List<ProductResponseDto> getData() {
        return data;
    }

    public void setData(List<ProductResponseDto> data) {
        this.data = data;
    }

    
}
