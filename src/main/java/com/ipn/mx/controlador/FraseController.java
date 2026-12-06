package com.ipn.mx.controlador;

import com.ipn.mx.modelo.dto.FraseDTO;
import com.ipn.mx.modelo.entidades.Frase;
import com.ipn.mx.servicio.FraseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Cambia el origen por la dirección real de tu cliente web.
@CrossOrigin(origins = {"http://localhost:4200"})
@RestController
@RequestMapping("/api/v1/frases")
public class FraseController {

    private final FraseService service;

    public FraseController(FraseService service) {
        this.service = service;
    }

    @GetMapping("/frase")
    @ResponseStatus(HttpStatus.OK)
    public List<Frase> readAll() {
        return service.findAll();
    }

    @GetMapping("/frase/random")
    @ResponseStatus(HttpStatus.OK)
    public Frase readRandom() {
        Frase f = service.aleatorio(service.findAll());
        if (f == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No hay frases registradas");
        }
        return f;
    }

    @GetMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Frase read(@PathVariable Long id) {
        Frase f = service.findById(id);
        if (f == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada: " + id);
        }
        return f;
    }

    @PostMapping("/frase")
    @ResponseStatus(HttpStatus.CREATED)
    public Frase create(@Valid @RequestBody FraseDTO frase) {
        return service.crear(frase);
    }

    @PutMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Frase update(@PathVariable Long id, @Valid @RequestBody FraseDTO frase) {
        Frase f = service.actualizar(id, frase);
        if (f == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada: " + id);
        }
        return f;
    }

    @DeleteMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
