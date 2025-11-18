package com.example.ClinicaSpringBootMartinez.repositories;

import com.example.ClinicaSpringBootMartinez.models.TarjetaProfesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITarjetaProfesional extends JpaRepository<TarjetaProfesional, Integer> {
}
