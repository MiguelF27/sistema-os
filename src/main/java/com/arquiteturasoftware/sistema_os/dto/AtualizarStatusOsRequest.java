package com.arquiteturasoftware.sistema_os.dto;

import com.arquiteturasoftware.sistema_os.model.enums.StatusOS;
import lombok.Data;

@Data
public class AtualizarStatusOsRequest {
    private StatusOS novoStatus;
    private String descricaoIntervencao;
}