package com.example.Crudh2.controller;

import com.example.Crudh2.repository.Producto;
import com.example.Crudh2.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> obtenerPro(){
        return productoService.listarProductos();
    }

    @PostMapping
    public Producto crearPro(@RequestBody Producto producto){
        return productoService.guardarProducto(producto);
    }




    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }

}
