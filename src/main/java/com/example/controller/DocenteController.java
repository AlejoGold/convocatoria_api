package com.example.controller;

import com.example.model.Docente;
import com.example.service.DocenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docentes")
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    // Crear docente
    @PostMapping
    public Docente crearDocente(@RequestBody Docente docente) {
        return docenteService.crearDocente(docente);
    }

    // Obtener todos los docentes
    @GetMapping
    public List<Docente> obtenerTodos() {
        return docenteService.obtenerTodos();
    }

    // Actualizar un docente
    @PutMapping("/{id}")
    public Docente actualizar(
            @PathVariable Long id,
            @RequestBody Docente docente
    ) {
        return docenteService.actualizarDocente(id, docente);
    }

    // Eliminar docente
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        docenteService.eliminarDocente(id);
        return "Docente eliminado correctamente";
    }
}