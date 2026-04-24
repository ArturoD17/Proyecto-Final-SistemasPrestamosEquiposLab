package com.sistema.backend.controller;

import com.sistema.backend.model.Usuario;
import com.sistema.backend.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    // GET - LISTAR
    @GetMapping
    public List<Usuario> obtenerUsuarios() {
        return service.listar();
    }

    // POST - CREAR
    @PostMapping
    public Usuario agregarUsuario(@RequestBody @Valid Usuario usuario) {
        return service.guardar(usuario);
    }

    // PUT - ACTUALIZAR
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable String id, @RequestBody @Valid Usuario usuario) {
        return service.actualizar(id, usuario);
    }

    // DELETE - ELIMINAR
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable String id) {
        service.eliminar(id);
        return "Usuario eliminado correctamente";
    }
}