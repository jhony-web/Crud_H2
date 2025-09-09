package com.example.Crudh2.controller;

import com.example.Crudh2.dto.ProductoDTO;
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

    @GetMapping("/buscar")
    public List<Producto> obtenerNombre(@RequestParam("nombre") String nombre){
        return productoService.buscarNombre(nombre);
    }

    @GetMapping("/buscarid/{id}")
    public Producto obtenerNombre(@PathVariable long id){
        return productoService.obtenerPorId(id);
    }


    @PostMapping("/crear")
    public Producto crearPro(@RequestBody Producto producto){
        return productoService.guardarProducto(producto);
    }

    @PostMapping("/mapper")
    public ProductoDTO crearProducto(@RequestBody ProductoDTO dto) {
        return productoService.guardarProducto(dto);
    }

    @PutMapping("/actualizar/{id}")
    public Producto actualizarPro(@PathVariable Long id, @RequestBody Producto pr){
        return productoService.actualizarProducto(id,pr);

    }

    @DeleteMapping("/borrar/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }


    @GetMapping("/filter")
    public List<Producto> getFilterByName(@RequestParam("nombre")String nombre){

        return this.productoService.getProductoFilterByName(nombre);
    }

}
