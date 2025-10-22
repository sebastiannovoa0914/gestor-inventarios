package com.registro.usuarios.controlador;

import com.registro.usuarios.modelo.Producto;
import com.registro.usuarios.modelo.Usuario;
import com.registro.usuarios.servicio.ProductoServicio;
import com.registro.usuarios.servicio.UsuarioServicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class InventarioControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private UsuarioServicio usuarioServicio;

    // Mostrar tabla de inventario del usuario logueado
    @GetMapping("/inventario")
    public String mostrarInventario(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        // Obtener email del usuario logueado
        String email = userDetails.getUsername();
        Usuario usuarioLogueado = usuarioServicio.buscarPorEmail(email);

        // Listar productos del usuario
        model.addAttribute("inventario", productoServicio.listarPorUsuario(usuarioLogueado.getId()));
        return "inventario"; // HTML de la tabla de inventario
    }

    @GetMapping("/inventario/eliminar/{id}")
    public String eliminarProducto(@PathVariable("id") Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        // Opcional: verificar que el producto pertenece al usuario logueado
        String email = userDetails.getUsername();
        Usuario usuarioLogueado = usuarioServicio.buscarPorEmail(email);

        Producto producto = productoServicio.buscarPorId(id);

        if (producto != null && producto.getUsuario().getId().equals(usuarioLogueado.getId())) {
            productoServicio.eliminar(id);
        }

        return "redirect:/inventario";
    }

    // Mostrar formulario para agregar producto
    @GetMapping("/inventario/nuevo")
    public String mostrarFormularioNuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        return "inventario-form"; // HTML del formulario
    }

    // Guardar el producto enviado desde el formulario
    @PostMapping("/inventario/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto,
            @AuthenticationPrincipal UserDetails userDetails) {
        // Obtener usuario logueado
        String email = userDetails.getUsername();
        Usuario usuarioLogueado = usuarioServicio.buscarPorEmail(email);

        // Asignar usuario al producto
        producto.setUsuario(usuarioLogueado);

        // Guardar producto
        productoServicio.guardar(producto);

        return "redirect:/inventario";
    }

    @GetMapping("/inventario/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id,
            Model model,
            @AuthenticationPrincipal UserDetails userDetails) {
        Usuario usuarioLogueado = usuarioServicio.buscarPorEmail(userDetails.getUsername());
        Producto producto = productoServicio.buscarPorId(id);

        if (producto != null && producto.getUsuario().getId().equals(usuarioLogueado.getId())) {
            model.addAttribute("producto", producto);
            return "inventario-form";
        }

        return "redirect:/inventario";
    }
}
