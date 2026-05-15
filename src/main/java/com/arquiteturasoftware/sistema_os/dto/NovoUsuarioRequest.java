package com.arquiteturasoftware.sistema_os.dto;

import com.arquiteturasoftware.sistema_os.model.enums.PapelUsuario;
import lombok.Data;

@Data
public class NovoUsuarioRequest {
    private String nome;
    private PapelUsuario papel;
}