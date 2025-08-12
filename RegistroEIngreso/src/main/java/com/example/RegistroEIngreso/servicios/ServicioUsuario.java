package com.example.RegistroEIngreso.servicios;

import com.example.RegistroEIngreso.modelos.usuario;
import com.example.RegistroEIngreso.repositorio.IRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioUsuario {
    @Autowired
    IRepositorio Repositorio;

    public boolean guardar(usuario datosDelUsuario){
        IRepositorio.save(datosDelUsuario);
        return true;
    }
}
