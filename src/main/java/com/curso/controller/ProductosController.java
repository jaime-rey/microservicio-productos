package com.curso.controller;

import com.curso.model.Producto;
import com.curso.service.ProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class ProductosController {

    private final ProductosService productoService;

    @Autowired
    public ProductosController(ProductosService productoService) {
        this.productoService = productoService;
    }

    @GetMapping(value="productos", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Producto> productos(){
        return productoService.productos();
    }

    @PutMapping(value="producto/{codigo}/{unidades}")
    public void actualizarStock(@PathVariable("codigo") int codigo, @PathVariable("unidades") int unidades){
        productoService.actualizarStock(codigo, unidades);
    }

    @GetMapping(value="precio/{codigo}", produces = MediaType.TEXT_PLAIN_VALUE)
    public String precioProducto(@PathVariable("codigo") int codigo){
        return String.valueOf(productoService.precioProducto(codigo));
    }
}
