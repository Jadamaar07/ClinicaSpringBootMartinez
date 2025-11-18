package com.example.ClinicaSpringBootMartinez.repositories;

import com.example.ClinicaSpringBootMartinez.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMedico extends JpaRepository<Medico, Integer>{

}
