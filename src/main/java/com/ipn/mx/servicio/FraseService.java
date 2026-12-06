package com.ipn.mx.servicio;

import com.ipn.mx.modelo.dto.FraseDTO;
import com.ipn.mx.modelo.entidades.Frase;

import java.util.List;

public interface FraseService {
    List<Frase> findAll();
    Frase findById(Long id);
    Frase crear(FraseDTO dto);
    Frase actualizar(Long id, FraseDTO dto);
    void delete(Long id);
    Frase aleatorio(List<Frase> lista);
}
