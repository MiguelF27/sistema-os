package com.arquiteturasoftware.sistema_os.repository;

import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository {
    List<Usuario> lerTodos();
    void salvarTodos(List<Usuario> usuarios);
}