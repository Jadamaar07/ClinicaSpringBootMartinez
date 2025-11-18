package com.example.ClinicaSpringBootMartinez.services;

import com.example.ClinicaSpringBootMartinez.repositories.IPaciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioPaciente {
    @Autowired
    private IPaciente repositorio; //Inyeccion de dependencia

}
