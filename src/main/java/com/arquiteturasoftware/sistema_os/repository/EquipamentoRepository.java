package com.arquiteturasoftware.sistema_os.repository;

import com.arquiteturasoftware.sistema_os.model.entities.Equipamento;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipamentoRepository {
    List<Equipamento> lerTodos();
    void salvarTodos(List<Equipamento> equipamentos);
}