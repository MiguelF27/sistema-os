package com.arquiteturasoftware.sistema_os.service;

import com.arquiteturasoftware.sistema_os.exceptions.AcessoNegadoException;
import com.arquiteturasoftware.sistema_os.model.entities.Equipamento;
import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.model.enums.PapelUsuario;
import com.arquiteturasoftware.sistema_os.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {
    private final EquipamentoRepository equipamentoRepository;
    private final AuthService authService;

    public EquipamentoService(EquipamentoRepository equipamentoRepository, AuthService authService) {
        this.equipamentoRepository = equipamentoRepository;
        this.authService = authService;
    }

    public void cadastrarEquipamento(String nome, String descricao) {
        Usuario logado = authService.getUsuarioLogado();

        if (logado == null || (logado.getPapel() != PapelUsuario.ATENDENTE && logado.getPapel() != PapelUsuario.ADMINISTRADOR)) {
            throw new AcessoNegadoException("Erro: Apenas Atendentes e Administradores podem cadastrar equipamentos.");
        }

        List<Equipamento> equipamentos = equipamentoRepository.lerTodos();
        int novoId = equipamentos.size() + 1;

        Equipamento novoEquipamento = new Equipamento(novoId, nome, descricao);
        equipamentos.add(novoEquipamento);

        equipamentoRepository.salvarTodos(equipamentos);
    }

    public List<Equipamento> listarEquipamentos() {
        return equipamentoRepository.lerTodos();
    }
}