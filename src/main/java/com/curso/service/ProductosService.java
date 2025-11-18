package com.curso.service;

import com.curso.model.Producto;

import java.util.List;

public interface ProductosService {
    List<Producto> productos();
    double precioProducto(int codigoProducto);
    void actualizarStock(int codigoProducto, int unidades);
}
