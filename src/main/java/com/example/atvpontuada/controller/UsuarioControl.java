package com.example.atvpontuada.controller;

import com.example.atvpontuada.model.Usuario;
import com.example.atvpontuada.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/usuarios")

public class UsuarioControl {
    private final UsuarioRepository repository;

    public UsuarioControl (UsuarioRepository repository) {
        this.repository = repository;
    };
    @GetMapping
    public List<Usuario> ListarTodos(){
      return repository.findAll();
    };
}
