package com.ipn.mx.modelo.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "Frase")

public class Frase implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_frase", nullable = false)
    private Long idFrase;
    @Column(name = "texto_frase", length = 500, nullable = false)
    private String textoFrase;
    @Column(name = "autor_frase", length = 150, nullable = false)
    private String autorFrase;
}
