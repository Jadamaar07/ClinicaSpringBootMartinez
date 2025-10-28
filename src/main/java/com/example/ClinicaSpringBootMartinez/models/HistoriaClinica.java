package com.example.ClinicaSpringBootMartinez.models;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private LocalDate fechaConsulta;
    @Column(nullable = false)
    private String motivoConsulta;
    @Column(nullable = false)
    private String antecedentes;
    @Column(nullable = false)
    private String diagnostico;
    @Column(nullable = false)
    private String tratamiento;
    @Column(nullable = false)
    private String indicaciones;
    @Column(length = 100,nullable = false)
    private String signosVitales;
    @Column(length = 100,nullable = false)
    private String observaciones;
    @Column(nullable = false)
    private LocalDate fechaRegistro;
    @Column(length = 100,nullable = false)
    private String tipoSangre;
    //Relacion 1:1
    @OneToOne
    @JoinColumn(name = "fk_paciente", referencedColumnName = "id")
    private Paciente paciente;

    public HistoriaClinica() {
    }

    public HistoriaClinica(String antecedentes, String diagnostico, LocalDate fechaConsulta, LocalDate fechaRegistro, Integer id, String indicaciones, String motivoConsulta, String observaciones, String signosVitales, String tipoSangre, String tratamiento) {
        this.antecedentes = antecedentes;
        this.diagnostico = diagnostico;
        this.fechaConsulta = fechaConsulta;
        this.fechaRegistro = fechaRegistro;
        this.id = id;
        this.indicaciones = indicaciones;
        this.motivoConsulta = motivoConsulta;
        this.observaciones = observaciones;
        this.signosVitales = signosVitales;
        this.tipoSangre = tipoSangre;
        this.tratamiento = tratamiento;
    }

    public String getAntecedentes() {
        return antecedentes;
    }

    public void setAntecedentes(String antecedentes) {
        this.antecedentes = antecedentes;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public LocalDate getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(LocalDate fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getSignosVitales() {
        return signosVitales;
    }

    public void setSignosVitales(String signosVitales) {
        this.signosVitales = signosVitales;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }
}
