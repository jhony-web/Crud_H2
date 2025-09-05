package com.example.Crudh2.service;

import com.example.Crudh2.repository.Producto;
import com.example.Crudh2.repository.ProductoReposity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoReposity productoReposity;

    public ProductoService(ProductoReposity productoReposity) {
        this.productoReposity = productoReposity;
    }

    public List<Producto> listarProductos(){
        return productoReposity.findAll();
    }

    public Producto guardarProducto(Producto producto){
        return productoReposity.save(producto);
    }






    public void eliminarProducto(Long id) {
        productoReposity.deleteById(id);
    }



}
