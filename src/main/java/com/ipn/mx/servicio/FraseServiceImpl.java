package com.ipn.mx.servicio;

import com.ipn.mx.modelo.dao.FraseDAO;
import com.ipn.mx.modelo.dto.FraseDTO;
import com.ipn.mx.modelo.entidades.Frase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class FraseServiceImpl implements FraseService {

    private final FraseDAO dao;

    public FraseServiceImpl(FraseDAO dao) {
        this.dao = dao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Frase> findAll() {
        return (List<Frase>) dao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Frase findById(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Frase crear(FraseDTO dto) {
        Frase frase = Frase.builder()
                .textoFrase(dto.textoFrase())
                .autorFrase(dto.autorFrase())
                .build();
        return dao.save(frase);
    }

    @Override
    @Transactional
    public Frase actualizar(Long id, FraseDTO dto) {
        Frase existente = dao.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setTextoFrase(dto.textoFrase());
        existente.setAutorFrase(dto.autorFrase());
        return dao.save(existente);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        dao.deleteById(id);
    }

    @Override
    public Frase aleatorio(List<Frase> listadefrases) {
        if (listadefrases == null || listadefrases.isEmpty()) {
            return null;
        }
        int indice = ThreadLocalRandom.current().nextInt(listadefrases.size());
        return listadefrases.get(indice);
    }
}
