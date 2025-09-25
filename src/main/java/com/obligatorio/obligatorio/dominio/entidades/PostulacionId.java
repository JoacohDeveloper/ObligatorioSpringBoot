package com.obligatorio.obligatorio.dominio.entidades;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class PostulacionId implements Serializable {
    @Column(name = "idOfertaTrabajo", nullable = false)
    private int _idOfertaTrabajo;

    @Column(name = "cedula", nullable = false)
    private String _cedula;

    public PostulacionId() {
    }

    public PostulacionId(int idOfertaTrabajo, String cedula) {
        this._idOfertaTrabajo = idOfertaTrabajo;
        this._cedula = cedula;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof PostulacionId))
            return false;
        PostulacionId that = (PostulacionId) o;
        return Objects.equals(_idOfertaTrabajo, that._idOfertaTrabajo) &&
                Objects.equals(_cedula, that._cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(_idOfertaTrabajo, _cedula);
    }

}
