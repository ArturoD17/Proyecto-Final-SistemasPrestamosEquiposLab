package com.sistema.backend.controller;

import com.sistema.backend.model.Prestamo;
import com.sistema.backend.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
@CrossOrigin("*")
public class PrestamoController {

    private final PrestamoService service;

    public PrestamoController(PrestamoService service) {
        this.service = service;
    }

    // GET
    @GetMapping
    public List<Prestamo> obtenerPrestamos() {
        return service.listar();
    }

    // POST
    @PostMapping
    public Prestamo agregarPrestamo(@RequestBody @Valid Prestamo prestamo) {
        return service.guardar(prestamo);
    }

    // PUT
    @PutMapping("/{id}")
    public Prestamo actualizar(@PathVariable String id,
                                @RequestBody @Valid Prestamo prestamo) {
        return service.actualizar(id, prestamo);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable String id) {
        service.eliminar(id);
        return "Préstamo eliminado correctamente";
    }
}