package com.senac.atividade1.controller;

import com.senac.atividade1.dto.request.AmbienteDtoRequest;
import com.senac.atividade1.dto.response.AmbienteDtoResponse;
import com.senac.atividade1.entity.Ambiente;
import com.senac.atividade1.service.AmbienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.internal.bytebuddy.asm.Advice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/ambiente")
@Tag(name="Ambiente", description = "API para gerenciamento dos Ambientes no sistema.")
public class AmbienteController {

    private final AmbienteService ambienteService;

    public AmbienteController(AmbienteService ambienteService) {
        this.ambienteService = ambienteService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar ambientes ativos.")
    public ResponseEntity<List<Ambiente>> listar(){
        return ResponseEntity.ok(ambienteService.listarAmbiente());
    }

    @GetMapping("/lsitarPorIdAmbiente/{idAmbiente}")
    @Operation(summary = "Listar ambiente no sistema pelo Id do ambiente")
    public ResponseEntity<Ambiente> listarPorIdAmbiente(@PathVariable("idAmbiente") Integer idAmbiente){
        Ambiente ambiente = ambienteService.listarAmbientePorId(idAmbiente);

        if(ambiente != null){
            return ResponseEntity.ok(ambiente);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar um novo ambiente no sistema.")
    public ResponseEntity<AmbienteDtoResponse> criar(@Valid @RequestBody AmbienteDtoRequest ambienteDtoRequest){
        return ResponseEntity.ok(ambienteService.salvar(ambienteDtoRequest));
    }

    @PutMapping("/atualizar/{idAmbiente}")
    @Operation(summary = "Atualiza todos os parametros de um ambiente.")
    public ResponseEntity<AmbienteDtoResponse> atualizar(
            @Valid @PathVariable("idAmbiente") Integer idAmbiente,
            @RequestBody AmbienteDtoRequest ambienteDtoRequest){
        return ResponseEntity.ok(ambienteService.atualizar(idAmbiente,ambienteDtoRequest));
    }

    @DeleteMapping("/apagar/{idAmbiente}")
    @Operation(summary = "Deleta um ambiente do sistema pelo id.")
    public ResponseEntity<AmbienteDtoResponse> apagar(@PathVariable("idAmbiente") Integer idAmbiente){
        ambienteService.apagar(idAmbiente);
        return ResponseEntity.noContent().build();
    }
}
