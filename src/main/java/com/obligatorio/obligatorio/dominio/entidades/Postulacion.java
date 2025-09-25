package com.obligatorio.obligatorio.dominio.entidades;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Entity
public class Postulacion {

    @EmbeddedId
    private PostulacionId _id;

    @Column(nullable = false)
    private LocalDate _fechaPostulacion;

    @ManyToOne(optional = false)
    @JoinColumn(name = "idOfertaTrabajo")
    @MapsId("idOfertaTrabajo")
    private OfertaTrabajo _ofertaTrabajo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cedula")
    @MapsId("cedula")
    private Postulante _postulante;

    public PostulacionId getId() {
        return _id;
    }

    public LocalDate getFechaPostulacion() {
        return _fechaPostulacion;
    }

    public void setFechaPostulacion(LocalDate _fechaPostulacion) {
        this._fechaPostulacion = _fechaPostulacion;
    }

    public OfertaTrabajo getOfertaTrabajo() {
        return _ofertaTrabajo;
    }

    public void setOfertaTrabajo(OfertaTrabajo _ofertaTrabajo) {
        this._ofertaTrabajo = _ofertaTrabajo;
    }

    public Postulante getPostulante() {
        return _postulante;
    }

    public void setPostulante(Postulante _postulante) {
        this._postulante = _postulante;
    }

}
