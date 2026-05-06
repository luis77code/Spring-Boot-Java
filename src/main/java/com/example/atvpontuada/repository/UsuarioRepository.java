package com.example.atvpontuada.repository;

import com.example.atvpontuada.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
