package com.arquiteturasoftware.sistema_os.repository.impl;

import com.arquiteturasoftware.sistema_os.model.entities.Equipamento;
import com.arquiteturasoftware.sistema_os.repository.EquipamentoRepository;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Repository
public class EquipamentoRepositoryTxtImpl implements EquipamentoRepository {
    private final String ARQUIVO = "equipamentos.txt";

    @Override
    public List<Equipamento> lerTodos() {
        List<Equipamento> equipamentos = new ArrayList<>();
        File file = new File(ARQUIVO);
        if (!file.exists()) return equipamentos;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    equipamentos.add(new Equipamento(Integer.parseInt(partes[0]), partes[1], partes[2]));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao ler equipamentos: " + e.getMessage());
        }
        return equipamentos;
    }

    @Override
    public void salvarTodos(List<Equipamento> equipamentos) {
        try (FileWriter fw = new FileWriter(ARQUIVO)) {
            for (Equipamento e : equipamentos) {
                fw.write(e.getId() + ";" + e.getNome() + ";" + e.getDescricao() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar equipamentos: " + e.getMessage());
        }
    }
}