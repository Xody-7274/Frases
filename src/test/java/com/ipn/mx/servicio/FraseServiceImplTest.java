package com.ipn.mx.servicio;

import com.ipn.mx.modelo.dao.FraseDAO;
import com.ipn.mx.modelo.dto.FraseDTO;
import com.ipn.mx.modelo.entidades.Frase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FraseServiceImplTest {

    @Mock
    private FraseDAO dao;

    @InjectMocks
    private FraseServiceImpl service;

    private static Frase frase(Long id, String texto, String autor) {
        return Frase.builder().idFrase(id).textoFrase(texto).autorFrase(autor).build();
    }

    @Test
    void findAllDevuelveLasFrasesDelDao() {
        List<Frase> frases = List.of(frase(1L, "Texto uno", "Autor uno"), frase(2L, "Texto dos", "Autor dos"));
        when(dao.findAll()).thenReturn(frases);

        List<Frase> resultado = service.findAll();

        assertEquals(2, resultado.size());
        assertSame(frases, resultado);
    }

    @Test
    void findByIdDevuelveLaFraseCuandoExiste() {
        Frase esperada = frase(1L, "Texto", "Autor");
        when(dao.findById(1L)).thenReturn(Optional.of(esperada));

        assertSame(esperada, service.findById(1L));
    }

    @Test
    void findByIdDevuelveNullCuandoNoExiste() {
        when(dao.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.findById(99L));
    }

    @Test
    void crearConvierteElDtoEnEntidadYLaGuarda() {
        when(dao.save(any(Frase.class))).thenAnswer(invocacion -> invocacion.getArgument(0));

        Frase creada = service.crear(new FraseDTO("Texto nuevo", "Autor nuevo"));

        ArgumentCaptor<Frase> captor = ArgumentCaptor.forClass(Frase.class);
        verify(dao).save(captor.capture());
        assertEquals("Texto nuevo", captor.getValue().getTextoFrase());
        assertEquals("Autor nuevo", captor.getValue().getAutorFrase());
        assertNull(captor.getValue().getIdFrase());
        assertNotNull(creada);
    }

    @Test
    void actualizarModificaLaFraseExistente() {
        Frase existente = frase(1L, "Texto viejo", "Autor viejo");
        when(dao.findById(1L)).thenReturn(Optional.of(existente));
        when(dao.save(existente)).thenReturn(existente);

        Frase actualizada = service.actualizar(1L, new FraseDTO("Texto nuevo", "Autor nuevo"));

        assertEquals("Texto nuevo", actualizada.getTextoFrase());
        assertEquals("Autor nuevo", actualizada.getAutorFrase());
        verify(dao).save(existente);
    }

    @Test
    void actualizarDevuelveNullCuandoNoExisteYNoGuarda() {
        when(dao.findById(99L)).thenReturn(Optional.empty());

        assertNull(service.actualizar(99L, new FraseDTO("Texto", "Autor")));
        verify(dao, never()).save(any(Frase.class));
    }

    @Test
    void deleteLlamaAlDaoConElId() {
        service.delete(5L);

        verify(dao).deleteById(5L);
    }

    @Test
    void aleatorioDevuelveNullConListaNula() {
        assertNull(service.aleatorio(null));
    }

    @Test
    void aleatorioDevuelveNullConListaVacia() {
        assertNull(service.aleatorio(List.of()));
    }

    @Test
    void aleatorioDevuelveElUnicoElemento() {
        Frase unica = frase(1L, "Texto", "Autor");

        assertSame(unica, service.aleatorio(List.of(unica)));
    }

    @Test
    void aleatorioDevuelveUnElementoDeLaLista() {
        List<Frase> frases = List.of(frase(1L, "Uno", "A"), frase(2L, "Dos", "B"), frase(3L, "Tres", "C"));

        assertTrue(frases.contains(service.aleatorio(frases)));
    }
}
