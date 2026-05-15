package com.arquiteturasoftware.sistema_os.repository;

import com.arquiteturasoftware.sistema_os.model.entities.OrdemServico;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdemServicoRepository {
    List<OrdemServico> lerTodos();
    void salvarTodos(List<OrdemServico> ordens);
}