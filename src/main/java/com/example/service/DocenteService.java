package com.example.service;

import com.example.model.Docente;
import com.example.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    // Crear docente
    public Docente crearDocente(Docente docente) {
        if (docenteRepository.existsByTipoDocumentoAndNumeroDocumento(
                docente.getTipoDocumento(),
                docente.getNumeroDocumento())) {
            throw new RuntimeException("Ya existe un docente con ese tipo y número de documento");
        }
        return docenteRepository.save(docente);
    }

    // Obtener todos los docentes
    public List<Docente> obtenerTodos() {
        return docenteRepository.findAll();
    }

    // Actualizar docente
    public Docente actualizarDocente(Long id, Docente docenteActualizado) {
        return docenteRepository.findById(id).map(d -> {
            d.setTipoDocumento(docenteActualizado.getTipoDocumento());
            d.setNumeroDocumento(docenteActualizado.getNumeroDocumento());
            d.setNombres(docenteActualizado.getNombres());
            d.setApellidos(docenteActualizado.getApellidos());
            d.setEmail(docenteActualizado.getEmail());
            d.setProfesion(docenteActualizado.getProfesion());
            return docenteRepository.save(d);
        }).orElseThrow(() -> new RuntimeException("El docente con ID " + id + " no existe"));
    }

    // Eliminar docente
    public void eliminarDocente(Long id) {
        if (!docenteRepository.existsById(id)) {
            throw new RuntimeException("El docente con ID " + id + " no existe");
        }
        docenteRepository.deleteById(id);
    }
}
