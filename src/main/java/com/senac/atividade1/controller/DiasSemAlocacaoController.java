package com.senac.atividade1.controller;

import com.senac.atividade1.dto.request.DiasSemAlocacaoDtoRequest;
import com.senac.atividade1.dto.response.DiasSemAlocacaoDtoResponse;
import com.senac.atividade1.entity.DiasSemAlocacao;
import com.senac.atividade1.service.DiasSemAlocacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/diasSemAlocacao")
@Tag(name="Dias Sem Alocação", description = "Api para gerenciar os dias sem alocação.")
public class DiasSemAlocacaoController {

    private final DiasSemAlocacaoService diasSemAlocacaoService;

    public DiasSemAlocacaoController(DiasSemAlocacaoService diasSemAlocacaoService) {
        this.diasSemAlocacaoService = diasSemAlocacaoService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar dias sem alocação no sistema.")
    public ResponseEntity<List<DiasSemAlocacao>> listar(){
        return ResponseEntity.ok(diasSemAlocacaoService.listarDiasSemAlocacao());
    }

    @GetMapping("/listarPorIdDiaSemAlocacao/{idDia}")
    @Operation(summary = "Listar dias sem alocação no sistema pelo Id.")
    public ResponseEntity<DiasSemAlocacao> listarPorIdDia(@PathVariable("idDia")  Integer idDia){
        DiasSemAlocacao dia = diasSemAlocacaoService.listarDiasSemAlocacaoPorId(idDia);
        if (dia != null){
            return ResponseEntity.ok(dia);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar um novo dia sem alocação no sistema.")
    public ResponseEntity<DiasSemAlocacaoDtoResponse> criar(@Valid @RequestBody DiasSemAlocacaoDtoRequest diasSemAlocacaoDtoRequest){
        return ResponseEntity.ok(diasSemAlocacaoService.salvar(diasSemAlocacaoDtoRequest));
    }

    @PutMapping("/atualizar/{idDia}")
    @Operation(summary = "Atualiza todos os parametros de um dia sem alocação.")
    public ResponseEntity<DiasSemAlocacaoDtoResponse> atualizar(@Valid @PathVariable("idDia") Integer idDia,
                                                                @RequestBody DiasSemAlocacaoDtoRequest diasSemAlocacaoDtoRequest){
        return ResponseEntity.ok(diasSemAlocacaoService.atualizar(idDia, diasSemAlocacaoDtoRequest));
    }

    @DeleteMapping("/apagar/{idDia}")
    @Operation(summary = "Deleta um dia sem alocação do sistema pelo Id.")
    public ResponseEntity<DiasSemAlocacaoDtoResponse> apagar(@PathVariable("idDia") Integer idDia){
        diasSemAlocacaoService.apagar(idDia);
        return ResponseEntity.noContent().build();
    }
}
