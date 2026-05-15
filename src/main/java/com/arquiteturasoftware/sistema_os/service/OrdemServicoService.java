package com.arquiteturasoftware.sistema_os.service;

import com.arquiteturasoftware.sistema_os.exceptions.AcessoNegadoException;
import com.arquiteturasoftware.sistema_os.exceptions.EntidadeNaoEncontradaException;
import com.arquiteturasoftware.sistema_os.exceptions.RegraNegocioException;
import com.arquiteturasoftware.sistema_os.model.entities.Intervencao;
import com.arquiteturasoftware.sistema_os.model.entities.OrdemServico;
import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.model.enums.PapelUsuario;
import com.arquiteturasoftware.sistema_os.model.enums.StatusOS;
import com.arquiteturasoftware.sistema_os.repository.OrdemServicoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class OrdemServicoService {
    private final OrdemServicoRepository ordemServicoRepository;
    private final AuthService authService;

    public OrdemServicoService(OrdemServicoRepository ordemServicoRepository, AuthService authService) {
        this.ordemServicoRepository = ordemServicoRepository;
        this.authService = authService;
    }

    // REMOVIDO: throws Exception
    public void criarOS(int idEquipamento, int idTecnico) {
        Usuario logado = authService.getUsuarioLogado();

        if (logado == null || (logado.getPapel() != PapelUsuario.ATENDENTE && logado.getPapel() != PapelUsuario.ADMINISTRADOR)) {
            throw new AcessoNegadoException("Sem permissão. Apenas Atendentes ou Administradores podem criar OS.");
        }

        List<OrdemServico> ordens = ordemServicoRepository.lerTodos();
        int novoId = ordens.size() + 1;

        // Ao criar, o status inicial é sempre ABERTA
        OrdemServico novaOS = new OrdemServico(novoId, idEquipamento, idTecnico, StatusOS.ABERTA, new java.util.ArrayList<>());
        ordens.add(novaOS);

        ordemServicoRepository.salvarTodos(ordens);
    }

    // REMOVIDO: throws Exception
    public void alterarStatusOS(int idOS, StatusOS novoStatus, String descricaoIntervencao) {
        Usuario logado = authService.getUsuarioLogado();

        if (logado == null || (logado.getPapel() != PapelUsuario.TECNICO && logado.getPapel() != PapelUsuario.ADMINISTRADOR)) {
            // CORRIGIDO: O if estava vazio. Adicionado o throw.
            throw new AcessoNegadoException("Apenas Técnicos e Administradores atualizam o status de uma OS.");
        }

        List<OrdemServico> ordens = ordemServicoRepository.lerTodos();
        boolean osEncontrada = false;

        for (OrdemServico os : ordens) {
            if (os.getId() == idOS) {
                // Regra de negócio: Técnico só altera sua própria OS
                if (logado.getPapel() == PapelUsuario.TECNICO && os.getIdTecnicoAtribuido() != logado.getId()) {
                    // CORRIGIDO: O if estava vazio. Adicionado o throw.
                    throw new RegraNegocioException("Operação inválida: Um técnico só pode alterar as suas próprias Ordens de Serviço.");
                }

                // Formata a data atual
                String dataAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

                os.setStatus(novoStatus);
                os.getHistorico().add(new Intervencao(dataAtual, descricaoIntervencao, logado.getId()));
                osEncontrada = true;
                break;
            }
        }

        if (!osEncontrada) {
            throw new EntidadeNaoEncontradaException("Nenhuma Ordem de Serviço encontrada com o ID: " + idOS);
        }

        ordemServicoRepository.salvarTodos(ordens);
    }

    public List<OrdemServico> listarOS() {
        return ordemServicoRepository.lerTodos();
    }
}