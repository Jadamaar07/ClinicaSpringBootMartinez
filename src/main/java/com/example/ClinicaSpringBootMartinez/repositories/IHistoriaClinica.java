package com.example.ClinicaSpringBootMartinez.repositories;

import com.example.ClinicaSpringBootMartinez.models.HistoriaClinica;
import com.example.ClinicaSpringBootMartinez.models.Paciente;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IHistoriaClinica extends JpaRepository<HistoriaClinica, Integer> {
}
