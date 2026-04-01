package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public  class UsuarioService {


    
    private List<Usuario> usuarios = Arrays.asList(
            new Usuario(1, "Juanito Perez",19),
            new Usuario(2, "Fulanirito de Tal",15),
            new Usuario(3, "Florencio Flores",23),
            new Usuario(1, "Pedro Pedracio",56),
            new Usuario(2, "Hernesto Hernandez",35),
            new Usuario(3, "María García",28)
    );




    public List<Usuario> obtenerTodos() {
        return usuarios;
    }




    public Usuario obtenerPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}