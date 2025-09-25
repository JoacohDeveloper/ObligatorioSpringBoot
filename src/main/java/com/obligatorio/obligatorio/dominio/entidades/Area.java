package com.obligatorio.obligatorio.dominio.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Area {
    @Id
    @Column(length = 24, name = "area")
    private String _area;

    public String getArea() {
        return _area;
    }

}
