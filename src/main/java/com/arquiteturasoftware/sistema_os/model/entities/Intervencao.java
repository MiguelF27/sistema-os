package com.arquiteturasoftware.sistema_os.model.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Cria todos os getters, setters, toString e equals automaticamente
@AllArgsConstructor // Cria o construtor com todos os parâmetros
@NoArgsConstructor // Cria um construtor vazio (exigido por muitos frameworks)
public class Intervencao {

    private String data;

    private String descricao;

    private int idTecnico;
}