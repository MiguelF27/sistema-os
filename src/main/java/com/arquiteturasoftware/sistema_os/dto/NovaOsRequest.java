package com.arquiteturasoftware.sistema_os.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data // Gera getters e setters automaticamente
public class NovaOsRequest {

    @NotNull(message = "O ID do equipamento é obrigatório")
    private Integer idEquipamento;

    @NotNull(message = "O ID do técnico é obrigatório")
    private Integer idTecnico;
}