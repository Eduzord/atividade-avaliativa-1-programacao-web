package com.senac.atividade1.controller;

import com.senac.atividade1.dto.request.RegistroUtilizacaoAmbienteDtoRequest;
import com.senac.atividade1.dto.response.RegistroUtilizacaoAmbienteDtoResponse;
import com.senac.atividade1.entity.RegistroUtilizacaoAmbiente;
import com.senac.atividade1.service.RegistroUtilizacaoAmbienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/registroUtilizacaoAmbiente")
@Tag(name = "Registro Utilizacao Ambiente", description = "API para gerenciar os registro de utilização do ambiente.")
public class RegistroUtilizacaoAmbienteController {

    private final RegistroUtilizacaoAmbienteService registroUtilizacaoAmbienteService;

    public RegistroUtilizacaoAmbienteController(RegistroUtilizacaoAmbienteService registroUtilizacaoAmbienteService) {
        this.registroUtilizacaoAmbienteService = registroUtilizacaoAmbienteService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar registros de utilização do ambiente.")
    public ResponseEntity<List<RegistroUtilizacaoAmbiente>> listar(){
        return ResponseEntity.ok(registroUtilizacaoAmbienteService.listarRegistroUtilizacaoAmbiente());
    }

    @GetMapping("listarPorIdRegistroUtilizacaoAmbiente/{idRegistro}")
    @Operation(summary = "Listar registro utilizacao ambiente pelo id.")
    public ResponseEntity<RegistroUtilizacaoAmbiente> listarPorIdRegistro(@PathVariable("idRegistro")Integer idRegistro){
        RegistroUtilizacaoAmbiente registro = registroUtilizacaoAmbienteService.listarRegistroUtilizacaoAmbientePorId(idRegistro);
        if(registro != null){
            return ResponseEntity.ok(registro);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Cria um novo registro de utilização de ambiente.")
    public ResponseEntity<RegistroUtilizacaoAmbienteDtoResponse> criar(@Valid @RequestBody RegistroUtilizacaoAmbienteDtoRequest registroUtilizacaoAmbienteDtoRequest){
        return ResponseEntity.ok(registroUtilizacaoAmbienteService.salvar(registroUtilizacaoAmbienteDtoRequest));
    }

    @PutMapping("/atualizar/{idRegistro}")
    @Operation(summary = "Atualiza todos os parametros de um registro de utilização de ambiente.")
    public ResponseEntity<RegistroUtilizacaoAmbienteDtoResponse> atualizar(@Valid @PathVariable("idRegistro") Integer idRegistro,
                                                                           @RequestBody RegistroUtilizacaoAmbienteDtoRequest registroUtilizacaoAmbienteDtoRequest){
        return ResponseEntity.ok(registroUtilizacaoAmbienteService.atualizar(idRegistro, registroUtilizacaoAmbienteDtoRequest));
    }

    @DeleteMapping("/apagar/{idRegistro}")
    @Operation(summary = "Deleta um registro de utilização de ambiente pelo Id.")
    public ResponseEntity<RegistroUtilizacaoAmbienteDtoResponse> apagar(@PathVariable("idRegistro") Integer idRegistro){
        registroUtilizacaoAmbienteService.apagar(idRegistro);
        return ResponseEntity.noContent().build();
    }
}
