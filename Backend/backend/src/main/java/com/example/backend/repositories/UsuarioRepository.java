package com.example.backend.repositories;

import com.example.backend.models.Usuario;
import org.springframework.stereotype.Repository;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    public List<Usuario> obtenerUsuariosDesdeArchivo() {
        List<Usuario> usuarios = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getResourceAsStream("/data/usuarios.txt")))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                Usuario u = new Usuario();
                u.setId(Long.parseLong(datos[0]));
                u.setClave(datos[1]);
                u.setTipo(datos[2]);
                u.setNombre(datos[3]);
                u.setUsername(datos[4]);
                u.setApellidoPaterno(datos[5]);
                u.setApellidoMaterno(datos[6]);
                u.setPassword(datos[7]);
                u.setTipoUsuario(datos[8]);
                u.setFechaInicioSesion(LocalDateTime.parse(datos[9]));
                u.setFechaFinSesion(LocalDateTime.parse(datos[10]));
                u.setEstatus(datos[11]);
                usuarios.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }
}