package com.example.atvpontuada.configuration;

import com.example.atvpontuada.model.Usuario;
import com.example.atvpontuada.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoad {
    @Bean
    public CommandLineRunner LoadDados(UsuarioRepository repository) {
        return args -> {
            repository.save(new Usuario("Luis", "Fernando", "111.111.111-11"));
            repository.save(new Usuario("Robert", "Vagner", "222.222.222-22"));
            repository.save(new Usuario("Luigi", "Stefano", "333.333.333-33"));
            repository.save(new Usuario("Renan", "Pereira", "444.444.444-44"));
            repository.save(new Usuario("Thiago", "Araújo", "555.555.555-55"));
        };
    }
}
