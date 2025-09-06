package com.example.Crudh2.service;

import com.example.Crudh2.dto.ProductoDTO;
import com.example.Crudh2.repository.Producto;
import com.example.Crudh2.repository.ProductoReposity;
import com.example.Crudh2.util.ProductoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoReposity productoReposity;
    private final ProductoMapper productoMapper;

    public ProductoService(ProductoReposity productoReposity, ProductoMapper productoMapper) {
        this.productoReposity = productoReposity;
        this.productoMapper = productoMapper;
    }

    public List<Producto> listarProductos(){
        return productoReposity.findAll();
    }

    public Producto guardarProducto(Producto producto){
        return productoReposity.save(producto);
    }

    public Producto actualizarProducto(Long id,Producto producto){
        Producto nuevo = productoReposity.findById(id).orElse(null);

        if(nuevo != null){
            nuevo.setNombre(producto.getNombre());
            nuevo.setPrecio(producto.getPrecio());
            return productoReposity.save(nuevo);
        }
        return null;
    }


    public void eliminarProducto(Long id) {

        productoReposity.deleteById(id);
    }

    public List<Producto> buscarNombre(String nombre){
        return productoReposity.findByNombre(nombre);
    }

    public List<Producto> getProductoFilterByName(String nombre){

        List<Producto> lslProducto = this.productoReposity.buscarPorNombre(nombre);
        return lslProducto;
    }


    public ProductoDTO guardarProducto(ProductoDTO dto) {
        Producto entidad = productoMapper.toEntity(dto);
        Producto guardado = productoReposity.save(entidad);
        return productoMapper.toDto(guardado);
    }

}
