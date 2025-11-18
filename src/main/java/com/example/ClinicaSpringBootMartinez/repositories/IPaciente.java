package com.example.ClinicaSpringBootMartinez.repositories;

import com.example.ClinicaSpringBootMartinez.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPaciente extends JpaRepository<Paciente, Integer> {

}
