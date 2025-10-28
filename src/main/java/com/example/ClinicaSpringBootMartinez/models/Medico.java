package com.example.ClinicaSpringBootMartinez.models;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 100, nullable = false)
    private String documentoIdentidad;
    @Column(length = 100, nullable = false)
    private String nombre;
    @Column(length = 100, nullable = false)
    private String apellido;
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
    @Column(length = 100, nullable = false)
    private String sexo;
    @Column(nullable = false)
    private Boolean tieneEspecialidad;
    @Column(length = 100, nullable = false)
    private String tipoEspecialidad;
    @Column(length = 100, nullable = false)
    private Integer añosExp;
    @Column(nullable = false)
    private LocalDate fechaRegistro;
    @Column(nullable = false)
    private String foto;

    //Relacion 1:1
    @OneToOne(mappedBy = "medico")
    private TarjetaProfesional tarjetaProfesional;


    public Medico() {
    }

    public Medico(String apellido, Integer añosExp, String documentoIdentidad, LocalDate fechaNacimiento, LocalDate fechaRegistro, String foto, Integer id, String nombre, String sexo, Boolean tieneEspecialidad, String tipoEspecialidad) {
        this.apellido = apellido;
        this.añosExp = añosExp;
        this.documentoIdentidad = documentoIdentidad;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaRegistro = fechaRegistro;
        this.foto = foto;
        this.id = id;
        this.nombre = nombre;
        this.sexo = sexo;
        this.tieneEspecialidad = tieneEspecialidad;
        this.tipoEspecialidad = tipoEspecialidad;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getAñosExp() {
        return añosExp;
    }

    public void setAñosExp(Integer añosExp) {
        this.añosExp = añosExp;
    }

    public String getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public void setDocumentoIdentidad(String documentoIdentidad) {
        this.documentoIdentidad = documentoIdentidad;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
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

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Boolean getTieneEspecialidad() {
        return tieneEspecialidad;
    }

    public void setTieneEspecialidad(Boolean tieneEspecialidad) {
        this.tieneEspecialidad = tieneEspecialidad;
    }

    public String getTipoEspecialidad() {
        return tipoEspecialidad;
    }

    public void setTipoEspecialidad(String tipoEspecialidad) {
        this.tipoEspecialidad = tipoEspecialidad;
    }
}
