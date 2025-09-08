package com.senac.atividade1.controller;

import com.senac.atividade1.dto.request.PlanejamentoAlocacaoDtoRequest;
import com.senac.atividade1.dto.response.PlanejamentoAlocacaoDtoResponse;
import com.senac.atividade1.entity.PlanejamentoAlocacao;
import com.senac.atividade1.service.PlanejamentoAlocacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/planejamentoAlocacao")
@Tag(name="Planejamento Alocação", description = "Api para gerenciamento do planejamento de alocação.")
public class PlanejamentoAlocacaoController {

    private final PlanejamentoAlocacaoService planejamentoAlocacaoService;

    public PlanejamentoAlocacaoController(PlanejamentoAlocacaoService planejamentoAlocacaoService) {
        this.planejamentoAlocacaoService = planejamentoAlocacaoService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar planejamentos de alocação no sistema")
    public ResponseEntity<List<PlanejamentoAlocacao>> listar(){
        return ResponseEntity.ok(planejamentoAlocacaoService.listarPlanejamentoAlocacao());
    }

    @GetMapping("/listarPorIdPlanejamentoAlocacao/{idPlanejamento}")
    @Operation(summary = "Listar planejamento de alocação pelo Id")
    public ResponseEntity<PlanejamentoAlocacao> listarPorIdPlanejamentoAlocacao(@PathVariable("idPlanejamento")Integer idPlanejamento){
        PlanejamentoAlocacao planejamentoAlocacao = planejamentoAlocacaoService.listarPlanejamentoAlocacaoPorId(idPlanejamento);

        if(planejamentoAlocacao != null){
           return ResponseEntity.ok(planejamentoAlocacao);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar um novo Planejamento de Alocação no sistema")
    public ResponseEntity<PlanejamentoAlocacaoDtoResponse> criar(@Valid @RequestBody PlanejamentoAlocacaoDtoRequest planejamentoAlocacaoDtoRequest){
        return ResponseEntity.ok(planejamentoAlocacaoService.salvar(planejamentoAlocacaoDtoRequest));
    }

    @PutMapping("/atualizar/{idPlanejamento}")
    @Operation(summary = "Atualiza todos os parametros de um planejamento de alocação no sistema.")
    public ResponseEntity<PlanejamentoAlocacaoDtoResponse> atualizar(@Valid @PathVariable("idPlanejamento") Integer idPlanejamento,
                                                                     @RequestBody PlanejamentoAlocacaoDtoRequest planejamentoAlocacaoDtoRequest){
        return ResponseEntity.ok(planejamentoAlocacaoService.atualizar(idPlanejamento, planejamentoAlocacaoDtoRequest));
    }

    @DeleteMapping("/apagar/{idPlanejamento}")
    @Operation(summary = "Deleta um planejamento de alocação no sistema pelo id.")
    public ResponseEntity<PlanejamentoAlocacaoDtoResponse> apagar(@PathVariable("idPlanejamento")Integer idPlanejamento){
        planejamentoAlocacaoService.apagar(idPlanejamento);
        return ResponseEntity.noContent().build();
    }
}
