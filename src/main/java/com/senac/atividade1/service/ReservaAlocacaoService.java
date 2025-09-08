package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.ReservaAlocacaoDtoRequest;
import com.senac.atividade1.dto.request.ReservaDtoRequest;
import com.senac.atividade1.dto.request.UsuarioDtoRequest;
import com.senac.atividade1.dto.response.ReservaAlocacaoDtoResponse;
import com.senac.atividade1.dto.response.UsuarioDtoResponse;
import com.senac.atividade1.entity.ReservaAlocacao;
import com.senac.atividade1.entity.Usuario;
import com.senac.atividade1.repository.ReservaAlocacaoRepository;
import com.senac.atividade1.repository.ReservaRepository;
import com.senac.atividade1.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaAlocacaoService {

    @Autowired
    private ModelMapper modelMapper;

    private final ReservaAlocacaoRepository reservaAlocacaoRepository;

    public ReservaAlocacaoService(ReservaAlocacaoRepository reservaAlocacaoRepository) {
        this.reservaAlocacaoRepository = reservaAlocacaoRepository;
    }

    public List<ReservaAlocacao> listarReservaAlocacao(){
        return this.reservaAlocacaoRepository.listarReservasAlocacaoAtivas();
    }

    public ReservaAlocacao listarReservaAlocacaoPorId(Integer idReserva){
        return this.reservaAlocacaoRepository.obterReservaAlocacaoAtivaPorId(idReserva);
    }

    public ReservaAlocacaoDtoResponse salvar(ReservaAlocacaoDtoRequest reservaAlocacaoDtoRequest){
        //Preciso passar os valores do objeto usuarioDto para o usuario
        ReservaAlocacao reserva = modelMapper.map(reservaAlocacaoDtoRequest, ReservaAlocacao.class);
        reserva.setStatus(1);

        ReservaAlocacao reservaSalva = this.reservaAlocacaoRepository.save(reserva);

        return modelMapper.map(reservaSalva, ReservaAlocacaoDtoResponse.class);
    }

    public ReservaAlocacaoDtoResponse atualizar(Integer idReserva, ReservaAlocacaoDtoRequest reservaALocacaoDtoRequest){
        ReservaAlocacao reserva = this.listarReservaAlocacaoPorId(idReserva);
        if (reserva != null){
            modelMapper.map(reservaALocacaoDtoRequest, reserva);
            ReservaAlocacao reservaTemp = this.reservaAlocacaoRepository.save(reserva);

            return modelMapper.map(reservaTemp,ReservaAlocacaoDtoResponse.class);
        }else{
            return null;
        }

    }


    public void apagar(Integer idReserva){
        ReservaAlocacao reserva = this.listarReservaAlocacaoPorId(idReserva);
        if (reserva != null) {
            this.reservaAlocacaoRepository.apagadorLogico(idReserva);
        }else{
            System.out.println("Id não existe no banco de dados.");
        }
    }
}
