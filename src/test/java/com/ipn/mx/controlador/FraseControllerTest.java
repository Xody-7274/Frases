package com.ipn.mx.controlador;

import com.ipn.mx.modelo.dto.FraseDTO;
import com.ipn.mx.modelo.entidades.Frase;
import com.ipn.mx.servicio.FraseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FraseControllerTest {

    @Mock
    private FraseService service;

    @InjectMocks
    private FraseController controller;

    private static Frase frase(Long id) {
        return Frase.builder().idFrase(id).textoFrase("Texto").autorFrase("Autor").build();
    }

    @Test
    void readAllDevuelveLasFrases() {
        List<Frase> frases = List.of(frase(1L), frase(2L));
        when(service.findAll()).thenReturn(frases);

        assertSame(frases, controller.readAll());
    }

    @Test
    void readRandomDevuelveUnaFrase() {
        List<Frase> frases = List.of(frase(1L));
        Frase elegida = frases.get(0);
        when(service.findAll()).thenReturn(frases);
        when(service.aleatorio(frases)).thenReturn(elegida);

        assertSame(elegida, controller.readRandom());
    }

    @Test
    void readRandomLanza404CuandoNoHayFrases() {
        List<Frase> vacia = List.of();
        when(service.findAll()).thenReturn(vacia);
        when(service.aleatorio(vacia)).thenReturn(null);

        ResponseStatusException error = assertThrows(ResponseStatusException.class, controller::readRandom);

        assertEquals(404, error.getStatusCode().value());
    }

    @Test
    void readDevuelveLaFraseCuandoExiste() {
        Frase existente = frase(1L);
        when(service.findById(1L)).thenReturn(existente);

        assertSame(existente, controller.read(1L));
    }

    @Test
    void readLanza404CuandoNoExiste() {
        when(service.findById(99L)).thenReturn(null);

        ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> controller.read(99L));

        assertEquals(404, error.getStatusCode().value());
    }

    @Test
    void createGuardaLaFraseConElServicio() {
        FraseDTO dto = new FraseDTO("Texto", "Autor");
        Frase creada = frase(1L);
        when(service.crear(dto)).thenReturn(creada);

        assertSame(creada, controller.create(dto));
    }

    @Test
    void updateDevuelveLaFraseActualizada() {
        FraseDTO dto = new FraseDTO("Nuevo", "Otro");
        Frase actualizada = frase(1L);
        when(service.actualizar(1L, dto)).thenReturn(actualizada);

        assertSame(actualizada, controller.update(1L, dto));
    }

    @Test
    void updateLanza404CuandoNoExiste() {
        FraseDTO dto = new FraseDTO("Nuevo", "Otro");
        when(service.actualizar(99L, dto)).thenReturn(null);

        ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> controller.update(99L, dto));

        assertEquals(404, error.getStatusCode().value());
    }

    @Test
    void deleteLlamaAlServicio() {
        controller.delete(3L);

        verify(service).delete(3L);
    }
}
