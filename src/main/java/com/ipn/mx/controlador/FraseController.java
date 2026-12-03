package com.ipn.mx.controlador;

import com.ipn.mx.modelo.entidades.Frase;
import com.ipn.mx.servicio.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
@CrossOrigin(origins = {"*"})
@RestController
@RequestMapping("/api/v1/frases")

public class FraseController {    @Autowired
    private FraseService service;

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
        return buscar(id);
    }

    @PostMapping("/frase")
    @ResponseStatus(HttpStatus.CREATED)
    public Frase create(@RequestBody Frase frase) {
        if(frase.getIdFrase()!=null && frase.getIdFrase()==0L) {
            frase.setIdFrase(null);
        }
        return service.save(frase);
    }

    @PutMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Frase update(@PathVariable Long id, @RequestBody Frase frase) {
        Frase f = buscar(id);
        f.setAutorFrase(frase.getAutorFrase());
        f.setTextoFrase(frase.getTextoFrase());
        return service.save(f);
    }

    @DeleteMapping("/frase/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    private Frase buscar(Long id) {
        Frase f = service.findById(id);
        if (f == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Frase no encontrada: " + id);
        }
        return f;
    }
}