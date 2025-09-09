package com.example.Crudh2.util;

import com.example.Crudh2.dto.ProductoDTO;

import com.example.Crudh2.repository.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    ProductoMapper INSTANCIA = Mappers.getMapper(ProductoMapper.class);

    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "precio", target = "price")
    ProductoDTO ProductotoDto(Producto producto);

    @Mapping(source = "name", target = "nombre")
    @Mapping(source = "price", target = "precio")
    Producto DtoToProducto(ProductoDTO dto);
}
