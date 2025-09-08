package com.senac.atividade1.controller;

import com.senac.atividade1.dto.request.ReservaAlocacaoDtoRequest;
import com.senac.atividade1.dto.response.ReservaAlocacaoDtoResponse;
import com.senac.atividade1.entity.ReservaAlocacao;
import com.senac.atividade1.service.ReservaAlocacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/reservaAlocacao")
@Tag(name = "Reserva Alocacao", description = "Api para gerenciamento da alocacao de reservas.")
public class ReservaAlocacaoController {

    private final ReservaAlocacaoService reservaAlocacaoService;

    public ReservaAlocacaoController(ReservaAlocacaoService reservaAlocacaoService) {
        this.reservaAlocacaoService = reservaAlocacaoService;
    }

    @GetMapping("/listar")
    @Operation(summary = "listar alocacao de reservas no sistema")
    public ResponseEntity<List<ReservaAlocacao>> listar(){
        return ResponseEntity.ok(reservaAlocacaoService.listarReservaAlocacao());
    }

    @GetMapping("/listarReservaAlocacaoPorId/{idReserva}")
    @Operation(summary = "Listar alocacao de reserva por id.")
    public ResponseEntity<ReservaAlocacao> listarPorIdReserva(@PathVariable("idReserva")Integer idReserva){
        ReservaAlocacao reserva = reservaAlocacaoService.listarReservaAlocacaoPorId(idReserva);

        if (reserva != null){
            return ResponseEntity.ok(reserva);
        }else{
            return ResponseEntity.noContent().build();
        }

    }

    @PostMapping("/criar")
    @Operation(summary = "Criar uma nova alocação de reserva no sistema")
    public ResponseEntity<ReservaAlocacaoDtoResponse> criar(@Valid @RequestBody ReservaAlocacaoDtoRequest reservaAlocacaoDtoRequest){
        return ResponseEntity.ok(reservaAlocacaoService.salvar(reservaAlocacaoDtoRequest));
    }

    @PutMapping("/atualizar/{idReserva}")
    @Operation(summary = "Atualiza todos os parametros de uma alocacao de reserva.")
    public ResponseEntity<ReservaAlocacaoDtoResponse> atualizar(@Valid @PathVariable("idReserva")Integer idReserva,
                                                                @RequestBody ReservaAlocacaoDtoRequest reservaAlocacaoDtoRequest){
        return ResponseEntity.ok(reservaAlocacaoService.atualizar(idReserva,reservaAlocacaoDtoRequest));
    }

    @DeleteMapping("/apagar/{idReserva}")
    @Operation(summary = "Deleta uma alocacao de reserva do sistema pelo seu id.")
    public ResponseEntity<ReservaAlocacaoDtoResponse> apagar(@PathVariable("idReserva")Integer idReserva){
        reservaAlocacaoService.apagar(idReserva);
        return ResponseEntity.noContent().build();
    }
}
