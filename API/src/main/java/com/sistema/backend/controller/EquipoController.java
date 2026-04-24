package com.sistema.backend.controller;

import com.sistema.backend.model.Equipo;
import com.sistema.backend.service.EquipoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipos")
@CrossOrigin("*")
public class EquipoController {

    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipo> listar() {
        return service.listar();
    }

    @PostMapping
    public Equipo guardar(@RequestBody @Valid Equipo equipo) {
        return service.guardar(equipo);
    }

    @PutMapping("/{id}")
    public Equipo actualizar(@PathVariable String id, @RequestBody @Valid Equipo equipo) {
        return service.actualizar(id, equipo);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable String id) {
        service.eliminar(id);
        return "Equipo eliminado correctamente";
    }
}