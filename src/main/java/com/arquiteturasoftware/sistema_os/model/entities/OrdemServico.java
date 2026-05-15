package com.arquiteturasoftware.sistema_os.model.entities;

import com.arquiteturasoftware.sistema_os.model.enums.StatusOS;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data // Cria todos os getters, setters, toString e equals automaticamente
@AllArgsConstructor // Cria o construtor com todos os parâmetros
@NoArgsConstructor // Cria um construtor vazio (exigido por muitos frameworks)

public class OrdemServico {

    private int id;

    private int idEquipamento;

    private int idTecnicoAtribuido;

    private StatusOS status;

    private List<Intervencao> historico; // Usando a Interface List ao invés da classe concreta
}