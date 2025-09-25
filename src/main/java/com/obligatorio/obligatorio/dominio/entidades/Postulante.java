
package com.obligatorio.obligatorio.dominio.entidades;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "cedula", referencedColumnName = "id")
public class Postulante extends Usuario {

    @Column(length = 8, name = "cedula", unique = true, nullable = false)
    private String _cedula;

    @Column(length = 24, nullable = false, name = "nombreCompleto")
    private String _nombreCompleto;

    @Column(nullable = false, name = "fechaNacimiento")
    private LocalDate _fechaNacimiento;

    @Column(nullable = false, name = "departamentoResidencia")
    private String _departamentoResidencia;

    @Column(length = 144, nullable = false, name = "fotografia")
    private String _fotografia;

    @Column(length = 144, nullable = false, name = "documento")
    private String _documento;

}
