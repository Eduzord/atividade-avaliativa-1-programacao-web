package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.AmbienteDtoRequest;
import com.senac.atividade1.dto.response.AmbienteDtoResponse;
import com.senac.atividade1.entity.Ambiente;
import com.senac.atividade1.repository.AmbienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmbienteService {

    @Autowired
    private ModelMapper modelMapper;

    public final AmbienteRepository ambienteRepository;

    public AmbienteService(AmbienteRepository ambienteRepository) {
        this.ambienteRepository = ambienteRepository;
    }

    public List<Ambiente> listarAmbiente(){
        return this.ambienteRepository.listarAmbientesAtivos();
    }

    public Ambiente listarAmbientePorId(Integer idAmbiente){
        return this.ambienteRepository.obterAmbienteAtivoPorId(idAmbiente);
    }

    public AmbienteDtoResponse salvar(AmbienteDtoRequest ambienteDtoRequest){
        Ambiente ambiente = modelMapper.map(ambienteDtoRequest, Ambiente.class);
        ambiente.setStatus(1);
        Ambiente ambienteSalvo = this.ambienteRepository.save(ambiente);

        return modelMapper.map(ambienteSalvo,AmbienteDtoResponse.class);
    }

    public AmbienteDtoResponse atualizar(Integer idAmbiente, AmbienteDtoRequest ambienteDtoRequest){
        Ambiente ambiente = this.listarAmbientePorId(idAmbiente);

        if (ambiente != null){
            modelMapper.map(ambienteDtoRequest, ambiente);
            Ambiente ambienteTemp = this.ambienteRepository.save(ambiente);

            return modelMapper.map(ambienteTemp, AmbienteDtoResponse.class);
        } else{
            return null;
        }
    }

    public void apagar(Integer idAmbiente){
        Ambiente ambiente = listarAmbientePorId(idAmbiente);
        if (ambiente != null){
            this.ambienteRepository.apagadorLogico(idAmbiente);
        }else{
            System.out.println("Id não existe no banco de dados");
        }
    }

}
