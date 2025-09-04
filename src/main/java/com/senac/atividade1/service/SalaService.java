package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.SalaDtoRequest;
import com.senac.atividade1.dto.response.SalaDtoResponse;
import com.senac.atividade1.entity.Sala;
import com.senac.atividade1.repository.SalaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    @Autowired
    private ModelMapper modelMapper;

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public List<Sala> listarSalas(){
        return this.salaRepository.findAll();
    }

    public Sala listarSalaPorId(Integer idSala){
        return this.salaRepository.findById(idSala).orElse(null);
    }

    public SalaDtoResponse salvar(SalaDtoRequest salaDtoRequest){
        Sala sala = modelMapper.map(salaDtoRequest, Sala.class);

        Sala salaSalva = this.salaRepository.save(sala);

        return modelMapper.map(salaSalva,SalaDtoResponse.class);
    }

    public SalaDtoResponse atualizar(Integer idSala, SalaDtoRequest salaDtoRequest){
        Sala sala = this.listarSalaPorId(idSala);
        if (sala != null){
            modelMapper.map(salaDtoRequest, sala);
            Sala salaTemp = this.salaRepository.save(sala);

            return modelMapper.map(salaTemp, SalaDtoResponse.class);
        }else{
            return null;
        }
    }

}
