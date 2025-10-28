package com.example.ClinicaSpringBootMartinez.models;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class TarjetaProfesional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 100, nullable = false)
    private String nombre;
    @Column(length = 100, nullable = false)
    private String apellido;
    @Column(length = 100, nullable = false)
    private String foto;
    @Column(length = 100, nullable = false)
    private String documentoIdentidad;
    @Column(length = 100, nullable = false)
    private String tipoDocumeto;
    @Column(length = 100, nullable = false)
    private String firma;
    @Column(length = 100, nullable = false)
    private String titulo;
    @Column(length = 100, nullable = false)
    private String numeroRegistro;
    @Column(nullable = false)
    private LocalDate fechExpedicion;

    //Relacion 1:1
    @OneToOne
    @JoinColumn(name = "fk_medico", referencedColumnName = "id")
    private Medico medico;


    public TarjetaProfesional() {
    }

    public TarjetaProfesional(String apellido, String documentoIdentidad, LocalDate fechExpedicion, String firma, String foto, Integer id, String nombre, String numeroRegistro, String tipoDocumeto, String titulo) {
        this.apellido = apellido;
        this.documentoIdentidad = documentoIdentidad;
        this.fechExpedicion = fechExpedicion;
        this.firma = firma;
        this.foto = foto;
        this.id = id;
        this.nombre = nombre;
        this.numeroRegistro = numeroRegistro;
        this.tipoDocumeto = tipoDocumeto;
        this.titulo = titulo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public LocalDate getFechExpedicion() {
        return fechExpedicion;
    }

    public void setFechExpedicion(LocalDate fechExpedicion) {
        this.fechExpedicion = fechExpedicion;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumeroRegistro() {
        return numeroRegistro;
    }

    public void setNumeroRegistro(String numeroRegistro) {
        this.numeroRegistro = numeroRegistro;
    }

    public String getTipoDocumeto() {
        return tipoDocumeto;
    }

    public void setTipoDocumeto(String tipoDocumeto) {
        this.tipoDocumeto = tipoDocumeto;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
