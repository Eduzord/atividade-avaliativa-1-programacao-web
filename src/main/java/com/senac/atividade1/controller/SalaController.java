package com.senac.atividade1.controller;


import com.senac.atividade1.dto.request.SalaDtoRequest;
import com.senac.atividade1.dto.response.SalaDtoResponse;
import com.senac.atividade1.entity.Sala;
import com.senac.atividade1.service.SalaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/sala")
@Tag(name="Sala", description = "API para gerenciamento das salas do sistema.")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar salas do sistema")
        public ResponseEntity<List<Sala>> listar(){
            return ResponseEntity.ok(salaService.listarSalas());
        }

    @GetMapping("/listarPorIdSala/{idSala}")
    @Operation(summary = "Listar salas do sistema pelo id.")
        public ResponseEntity<Sala> listarPorIdSala(@PathVariable("idSala") Integer idSala){
        Sala sala = salaService.listarSalaPorId(idSala);

        if (sala != null){
            return ResponseEntity.ok(sala);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar uma nova sala.")
    public ResponseEntity<SalaDtoResponse> criar(@Valid @RequestBody SalaDtoRequest salaDtoRequest){
        return ResponseEntity.ok(salaService.salvar(salaDtoRequest));
    }

    }

