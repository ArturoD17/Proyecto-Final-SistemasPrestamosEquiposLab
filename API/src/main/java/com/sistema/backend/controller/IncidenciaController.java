package com.sistema.backend.controller;

import com.sistema.backend.model.Incidencia;
import com.sistema.backend.service.IncidenciaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
@CrossOrigin("*")
public class IncidenciaController {

    private final IncidenciaService service;

    public IncidenciaController(IncidenciaService service) {
        this.service = service;
    }

    // GET
    @GetMapping
    public List<Incidencia> obtenerIncidencias() {
        return service.listar();
    }

    // POST
    @PostMapping
    public Incidencia agregarIncidencia(@RequestBody @Valid Incidencia incidencia) {
        return service.guardar(incidencia);
    }

    // PUT
    @PutMapping("/{id}")
    public Incidencia actualizar(@PathVariable String id,
                                 @RequestBody @Valid Incidencia incidencia) {
        return service.actualizar(id, incidencia);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable String id) {
        service.eliminar(id);
        return "Incidencia eliminada correctamente";
    }
}