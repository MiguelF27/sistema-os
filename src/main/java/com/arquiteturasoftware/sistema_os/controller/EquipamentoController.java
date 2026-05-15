package com.arquiteturasoftware.sistema_os.controller;

import com.arquiteturasoftware.sistema_os.dto.NovoEquipamentoRequest;
import com.arquiteturasoftware.sistema_os.model.entities.Equipamento;
import com.arquiteturasoftware.sistema_os.service.EquipamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {
    private final EquipamentoService equipamentoService;

    public EquipamentoController(EquipamentoService equipamentoService) {
        this.equipamentoService = equipamentoService;
    }

    @PostMapping
    public ResponseEntity<String> cadastrar(@RequestBody NovoEquipamentoRequest request) {
        equipamentoService.cadastrarEquipamento(request.getNome(), request.getDescricao());
        return ResponseEntity.status(HttpStatus.CREATED).body("Equipamento cadastrado com sucesso!");
    }

    @GetMapping
    public ResponseEntity<List<Equipamento>> listar() {
        return ResponseEntity.ok(equipamentoService.listarEquipamentos());
    }
}