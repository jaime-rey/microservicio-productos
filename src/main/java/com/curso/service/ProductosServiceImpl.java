package com.curso.service;

import com.curso.dao.ProductosDao;
import com.curso.model.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosServiceImpl implements ProductosService {


    private final ProductosDao productoDao;

    @Autowired
    public ProductosServiceImpl(ProductosDao productoDao) {
        this.productoDao = productoDao;
    }

    @Override
    public List<Producto> productos() {
        return productoDao.findAll();
    }

    @Override
    public double precioProducto(int codigoProducto) {
        Producto producto = productoDao.findById(codigoProducto).orElse(null);
        assert producto != null;
        return producto.getPrecioUnitario();
    }

    @Override
    public void actualizarStock(int codigoProducto, int unidades) {

        Producto producto = productoDao.findById(codigoProducto).orElse(null);
        if (producto != null && producto.getStock() >= unidades) {
            producto.setStock(producto.getStock() - unidades);
            productoDao.save(producto);
        }

    }
}
