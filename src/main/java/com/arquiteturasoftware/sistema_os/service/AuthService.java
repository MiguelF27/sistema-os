package com.arquiteturasoftware.sistema_os.service;

import com.arquiteturasoftware.sistema_os.exceptions.EntidadeNaoEncontradaException;
import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private Usuario usuarioLogado;

    // Injeção de Dependência (DIP)
    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // REMOVIDO: throws Exception
    public void login(int idUsuario) {
        List<Usuario> usuarios = usuarioRepository.lerTodos();
        for (Usuario u : usuarios) {
            if (u.getId() == idUsuario) {
                this.usuarioLogado = u;
                return; // Achou e logou
            }
        }

        // CORRIGIDO: Se o loop terminar e não achar ninguém, lança o erro!
        throw new EntidadeNaoEncontradaException("Usuário não encontrado com o ID: " + idUsuario);
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }
}