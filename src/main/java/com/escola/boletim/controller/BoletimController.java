package com.escola.boletim.controller;

import com.escola.boletim.dto.BoletimDadosDTO;
import com.escola.boletim.dto.NotaDTO;
import com.escola.boletim.service.BoletimService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boletim")
@CrossOrigin(origins = "http://localhost:4200") // Libera o acesso para o Angular
@Tag(name = "Boletim", description = "Endpoints para gerenciamento de boletim escolar")
public class BoletimController {

    @Autowired
    private BoletimService service;

    @GetMapping
    @Operation(summary = "Carregar dados do boletim", description = "Retorna todos os dados do boletim incluindo alunos, avaliações e notas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Dados carregados com sucesso")
    })
    public BoletimDadosDTO carregarDados() {
        return service.buscarDados();
    }

    @PostMapping
    @Operation(summary = "Salvar notas", description = "Salva ou atualiza um lote de notas dos alunos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notas salvas com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public void salvarNotas(@RequestBody List<NotaDTO> notas) {
        service.salvarLote(notas);
    }
}