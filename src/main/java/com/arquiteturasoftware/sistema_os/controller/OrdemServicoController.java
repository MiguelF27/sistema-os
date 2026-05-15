package com.arquiteturasoftware.sistema_os.controller;

import com.arquiteturasoftware.sistema_os.dto.AtualizarStatusOsRequest;
import com.arquiteturasoftware.sistema_os.dto.NovaOsRequest;
import com.arquiteturasoftware.sistema_os.model.entities.OrdemServico;
import com.arquiteturasoftware.sistema_os.service.OrdemServicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ordens")
public class OrdemServicoController {
    private final OrdemServicoService osService;

    public OrdemServicoController(OrdemServicoService osService) {
        this.osService = osService;
    }

    @PostMapping
    public ResponseEntity<String> criar(@RequestBody NovaOsRequest request) {
        osService.criarOS(request.getIdEquipamento(), request.getIdTecnico());
        return ResponseEntity.status(HttpStatus.CREATED).body("OS criada com sucesso!");
    }

    @PatchMapping("/{id}/status") // Usamos PATCH para atualizações parciais
    public ResponseEntity<String> atualizarStatus(@PathVariable int id, @RequestBody AtualizarStatusOsRequest request) {
        osService.alterarStatusOS(id, request.getNovoStatus(), request.getDescricaoIntervencao());
        return ResponseEntity.ok("Status da OS atualizado!");
    }

    @GetMapping
    public ResponseEntity<List<OrdemServico>> listar() {
        return ResponseEntity.ok(osService.listarOS());
    }
}