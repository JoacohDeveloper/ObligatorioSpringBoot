package com.obligatorio.obligatorio.dominio.entidades;

import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "rut", referencedColumnName = "id")
public class Cliente extends Usuario {

    @Column(length = 45, name = "rut", unique = true, nullable = false)
    private String _rut;

    @Column(length = 24, nullable = false, name = "nombre")
    private String _nombre;

    @Column(nullable = false, name = "urlWeb")
    private String _urlWeb;

    public String getRut() {
        return _rut;
    }

    public String getNombre() {
        return _nombre;
    }

    public String getUrlWeb() {
        return _urlWeb;
    }

    public void setNombre(String _nombre) {
        this._nombre = _nombre;
    }

    public void setUrlWeb(String _urlWeb) {
        this._urlWeb = _urlWeb;
    }

}
