package com.arquiteturasoftware.sistema_os.service;

import com.arquiteturasoftware.sistema_os.exceptions.AcessoNegadoException;
import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.model.enums.PapelUsuario;
import com.arquiteturasoftware.sistema_os.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final AuthService authService;

    public UsuarioService(UsuarioRepository usuarioRepository, AuthService authService) {
        this.usuarioRepository = usuarioRepository;
        this.authService = authService;
    }

    // REMOVIDO: throws Exception (não é necessário para RuntimeExceptions)
    public void cadastrarUsuario(String nome, PapelUsuario papel) {
        Usuario logado = authService.getUsuarioLogado();

        // Regra de Negócio: Somente admin cadastra
        if (logado == null || logado.getPapel() != PapelUsuario.ADMINISTRADOR) {
            // LANÇANDO A EXCEÇÃO CORRETAMENTE:
            throw new AcessoNegadoException("Erro: Apenas Administradores podem cadastrar novos usuários.");
        }

        List<Usuario> usuarios = usuarioRepository.lerTodos();
        int novoId = usuarios.size() + 1;

        Usuario novoUsuario = new Usuario(novoId, nome, papel);
        usuarios.add(novoUsuario);

        usuarioRepository.salvarTodos(usuarios);
    }

    // REMOVIDO: throws Exception
    public List<Usuario> listarUsuarios() {
        Usuario logado = authService.getUsuarioLogado();

        if (logado == null || logado.getPapel() != PapelUsuario.ADMINISTRADOR) {
            // LANÇANDO A EXCEÇÃO CORRETAMENTE:
            throw new AcessoNegadoException("Erro: Apenas o administrador pode visualizar os usuários cadastrados.");
        }

        return usuarioRepository.lerTodos();
    }
}