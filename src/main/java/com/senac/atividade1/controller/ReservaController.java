package com.senac.atividade1.controller;


import com.senac.atividade1.dto.request.ReservaDtoRequest;
import com.senac.atividade1.dto.response.ReservaDtoResponse;
import com.senac.atividade1.entity.Reserva;
import com.senac.atividade1.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/reserva")
@Tag(name = "Reserva", description = "API para gerenciamento das reservas.")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/listar")
    @Operation(summary = "Listar reservas no sistema")
    public ResponseEntity<List<Reserva>> listar(){
        return ResponseEntity.ok(reservaService.listarReservas());
    }

    @GetMapping("/listarPorIdReserva/{idReserva}")
    @Operation(summary = "Listar reserva do sistema pelo Id.")
    public ResponseEntity<Reserva> listarPorIdReserva(@PathVariable("idReserva") Integer idReserva){
        Reserva reserva = reservaService.listarReservaPorId(idReserva);

        if(reserva != null){
            return ResponseEntity.ok(reserva);
        }else{
            return ResponseEntity.noContent().build();
        }
    }

    @PostMapping("/criar")
    @Operation(summary = "Cria uma nova reserva.")
    public ResponseEntity<ReservaDtoResponse> criar(@Valid @RequestBody ReservaDtoRequest reservaDtoRequest){
        return ResponseEntity.ok(reservaService.salvar(reservaDtoRequest));
    }
}
