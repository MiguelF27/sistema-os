package com.arquiteturasoftware.sistema_os.repository.impl;

import com.arquiteturasoftware.sistema_os.model.entities.Usuario;
import com.arquiteturasoftware.sistema_os.model.enums.PapelUsuario;
import com.arquiteturasoftware.sistema_os.repository.UsuarioRepository;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Repository
public class UsuarioRepositoryTxtImpl implements UsuarioRepository {
    private final String ARQUIVO = "usuarios.txt";

    @Override
    public List<Usuario> lerTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        File file = new File(ARQUIVO);
        if (!file.exists()) return usuarios;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] partes = linha.split(";");
                if (partes.length == 3) {
                    int id = Integer.parseInt(partes[0]);
                    String nome = partes[1];
                    // Convertendo a String do TXT de volta para nosso Enum
                    PapelUsuario papel = PapelUsuario.valueOf(partes[2]);
                    usuarios.add(new Usuario(id, nome, papel));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Erro ao ler o arquivo de usuários: " + e.getMessage());
        }
        return usuarios;
    }

    @Override
    public void salvarTodos(List<Usuario> usuarios) {
        try (FileWriter fw = new FileWriter(ARQUIVO)) {
            for (Usuario u : usuarios) {
                // Salvando separadinho por ponto e vírgula
                fw.write(u.getId() + ";" + u.getNome() + ";" + u.getPapel().name() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo de usuários: " + e.getMessage());
        }
    }
}