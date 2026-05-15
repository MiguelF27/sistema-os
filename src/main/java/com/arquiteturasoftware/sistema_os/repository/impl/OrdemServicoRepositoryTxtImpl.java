package com.arquiteturasoftware.sistema_os.repository.impl;

import com.arquiteturasoftware.sistema_os.model.entities.Intervencao;
import com.arquiteturasoftware.sistema_os.model.entities.OrdemServico;
import com.arquiteturasoftware.sistema_os.model.enums.StatusOS;
import com.arquiteturasoftware.sistema_os.repository.OrdemServicoRepository;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Repository
public class OrdemServicoRepositoryTxtImpl implements OrdemServicoRepository {
    private final String ARQUIVO = "ordens.txt";

    @Override
    public List<OrdemServico> lerTodos() {
        List<OrdemServico> ordens = new ArrayList<>();
        File file = new File(ARQUIVO);
        if (!file.exists()) return ordens;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] partes = linha.split(";");
                if (partes.length >= 4) {
                    OrdemServico os = new OrdemServico(
                            Integer.parseInt(partes[0]), Integer.parseInt(partes[1]),
                            Integer.parseInt(partes[2]), StatusOS.valueOf(partes[3]),
                            new java.util.ArrayList<>()
                    );

                    // Lendo o histórico (se existir na posição 4)
                    if (partes.length == 5 && !partes[4].isEmpty()) {
                        String[] intervencoes = partes[4].split("#");
                        for (String intv : intervencoes) {
                            String[] dadosIntv = intv.split(",");
                            if(dadosIntv.length == 3) {
                                os.getHistorico().add(new Intervencao(dadosIntv[0], dadosIntv[1], Integer.parseInt(dadosIntv[2])));
                            }
                        }
                    }
                    ordens.add(os);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao ler ordens de serviço: " + e.getMessage());
        }
        return ordens;
    }

    @Override
    public void salvarTodos(List<OrdemServico> ordens) {
        try (FileWriter fw = new FileWriter(ARQUIVO)) {
            for (OrdemServico os : ordens) {
                StringBuilder linha = new StringBuilder();
                linha.append(os.getId()).append(";").append(os.getIdEquipamento()).append(";")
                        .append(os.getIdTecnicoAtribuido()).append(";").append(os.getStatus().name()).append(";");

                // Salvando o histórico corrigido
                for (Intervencao i : os.getHistorico()) {
                    linha.append(i.getData()).append(",").append(i.getDescricao()).append(",").append(i.getIdTecnico()).append("#");
                }
                fw.write(linha.toString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar ordens: " + e.getMessage());
        }
    }
}