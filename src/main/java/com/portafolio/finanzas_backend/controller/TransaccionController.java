package com.portafolio.finanzas_backend.controller;

import com.portafolio.finanzas_backend.model.Transaccion;
import com.portafolio.finanzas_backend.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transacciones") // Esta será la URL base de tu API
@CrossOrigin(origins = "*") // Permite que React (en otro puerto) se conecte sin bloqueos
public class TransaccionController {

    @Autowired
    private TransaccionRepository repository;

    // 1. Obtener todas las transacciones (GET)
    @GetMapping
    public List<Transaccion> obtenerTodas() {
        return repository.findAll();
    }

    // 2. Guardar una nueva transacción (POST)
    @PostMapping
    public Transaccion crear(@RequestBody Transaccion nueva) {
        if (nueva.getFecha() == null) {
            nueva.setFecha(LocalDate.now()); // Si no mandan fecha, pone la de hoy
        }
        return repository.save(nueva);
    }

    // 3. Eliminar una transacción por ID (DELETE)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
