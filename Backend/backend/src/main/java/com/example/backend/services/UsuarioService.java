package com.example.backend.services;

import com.example.backend.models.Usuario;
import com.example.backend.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> usuarios = repository.obtenerUsuariosDesdeArchivo();
        LocalDateTime ahora = LocalDateTime.now();

        for (Usuario u : usuarios) {
            Duration duracion = Duration.between(u.getFechaInicioSesion(), ahora);
            long horas = duracion.toHours();
            long minutos = duracion.toMinutesPart();
            u.setTiempoEnLinea(horas + "h " + minutos + "m");
        }
        return usuarios;
    }

    public Optional<Usuario> validarLogin(String username, String password) {
        return obtenerTodosLosUsuarios().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst();
    }
}