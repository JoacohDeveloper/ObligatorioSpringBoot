package com.obligatorio.obligatorio.dominio.entidades;

import java.time.LocalDate;

import org.hibernate.annotations.Check;

import jakarta.persistence.*;

@Entity
@Check(constraints = "fecha_cierre > fecha_publicacion")
public class OfertaTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int _id;

    @Column(nullable = false, name = "fechaPublicacion")
    private LocalDate _fechaPublicacion;

    @Column(nullable = false, name = "fechaCierre")
    private LocalDate _fechaCierre;

    @Column(nullable = false, length = 45, name = "titulo")
    private String _titulo;

    @Column(nullable = false, name = "descripcionDetallada")
    private String _descripcionDetallada;

    @Column(nullable = false, name = "puestoVacantes")
    private int _puestoVacantes;

    // relaciones
    @ManyToOne(optional = false)
    @JoinColumn(name = "rut")
    @Column(nullable = false)
    private Cliente _cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "nombreArea")
    @Column(nullable = false)
    private Area _area;

    public int getId() {
        return _id;
    }

    public LocalDate getFechaPublicacion() {
        return _fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate _fechaPublicacion) {
        this._fechaPublicacion = _fechaPublicacion;
    }

    public LocalDate getFechaCierre() {
        return _fechaCierre;
    }

    public void setFechaCierre(LocalDate _fechaCierre) {
        this._fechaCierre = _fechaCierre;
    }

    public String getTitulo() {
        return _titulo;
    }

    public void setTitulo(String _titulo) {
        this._titulo = _titulo;
    }

    public String getDescripcionDetallada() {
        return _descripcionDetallada;
    }

    public void setDescripcionDetallada(String _descripcionDetallada) {
        this._descripcionDetallada = _descripcionDetallada;
    }

    public int getPuestoVacantes() {
        return _puestoVacantes;
    }

    public void setPuestoVacantes(int _puestoVacantes) {
        this._puestoVacantes = _puestoVacantes;
    }

    public Cliente getCliente() {
        return _cliente;
    }

    public void setCliente(Cliente _cliente) {
        this._cliente = _cliente;
    }

    public Area getArea() {
        return _area;
    }

    public void setArea(Area _area) {
        this._area = _area;
    }

}
