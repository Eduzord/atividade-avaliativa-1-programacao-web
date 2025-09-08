package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.ReservaDtoRequest;
import com.senac.atividade1.dto.response.ReservaDtoResponse;
import com.senac.atividade1.entity.Reserva;
import com.senac.atividade1.repository.ReservaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ModelMapper modelMapper;

    public final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public List<Reserva> listarReservas(){
        return this.reservaRepository.findAll();
    }

    public Reserva listarReservaPorId(Integer idReserva){
        return this.reservaRepository.findById(idReserva).orElse(null);
    }

    public ReservaDtoResponse salvar(ReservaDtoRequest reservaDtoRequest){
        Reserva reserva = modelMapper.map(reservaDtoRequest, Reserva.class);

        Reserva reservaSalva = this.reservaRepository.save(reserva);

        return modelMapper.map(reservaSalva,ReservaDtoResponse.class);
    }

    public ReservaDtoResponse atualizar(Integer idReserva, ReservaDtoRequest reservaDtoRequest){
        Reserva reserva = this.listarReservaPorId(idReserva);

        if (reserva != null){
            modelMapper.map(reservaDtoRequest,reserva);
            Reserva reservaTemp = this.reservaRepository.save(reserva);

            return modelMapper.map(reservaTemp, ReservaDtoResponse.class);
        }
        else{
            return null;
        }
    }
}
