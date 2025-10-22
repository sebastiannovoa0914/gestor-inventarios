package com.registro.usuarios.servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.registro.usuarios.modelo.Producto;
import com.registro.usuarios.repositorio.ProductoRepositorio;

@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    // Guardar o actualizar producto
    public void guardar(Producto producto) {
        productoRepositorio.save(producto);
    }

    // Listar productos de un usuario
    public List<Producto> listarPorUsuario(Long usuarioId) {
        return productoRepositorio.findByUsuarioId(usuarioId);
    }

    // Buscar producto por id
    public Producto buscarPorId(Long id) {
        Optional<Producto> producto = productoRepositorio.findById(id);
        return producto.orElse(null); // devuelve null si no existe
    }

    // Eliminar producto por id
    public void eliminar(Long id) {
        productoRepositorio.deleteById(id);
    }
}
