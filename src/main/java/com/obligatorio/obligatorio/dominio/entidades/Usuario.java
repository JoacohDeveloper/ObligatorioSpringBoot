package com.obligatorio.obligatorio.dominio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuario {
    @Column(length = 24, nullable = false, name = "nombreCompleto")
    private String _nombreCompleto;

    @Column(length = 51, nullable = false, name = "claveAcceso")
    private String _claveAcceso;

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int _id;

    public String getNombreCompleto() {
        return _nombreCompleto;
    }

    public void setNombreCompleto(String _nombreCompleto) {
        this._nombreCompleto = _nombreCompleto;
    }

    public String getClaveAcceso() {
        return _claveAcceso;
    }

    public void setClaveAcceso(String _claveAcceso) {
        this._claveAcceso = _claveAcceso;
    }

    public int getId() {
        return _id;
    }

}
