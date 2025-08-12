package com.example.RegistroEIngreso.repositorio;

import com.example.RegistroEIngreso.modelos.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRepositorio extends JpaRepository<usuario,Integer> {
}
