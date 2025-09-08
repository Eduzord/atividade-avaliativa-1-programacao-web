package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.RegistroUtilizacaoAmbienteDtoRequest;
import com.senac.atividade1.dto.response.RegistroUtilizacaoAmbienteDtoResponse;
import com.senac.atividade1.entity.RegistroUtilizacaoAmbiente;
import com.senac.atividade1.repository.RegistroUtilizacaoAmbienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistroUtilizacaoAmbienteService {

    @Autowired
    private ModelMapper modelMapper;

    private final RegistroUtilizacaoAmbienteRepository registroUtilizacaoAmbienteRepository;

    public RegistroUtilizacaoAmbienteService(RegistroUtilizacaoAmbienteRepository registroUtilizacaoAmbienteRepository) {
        this.registroUtilizacaoAmbienteRepository = registroUtilizacaoAmbienteRepository;
    }

    public List<RegistroUtilizacaoAmbiente> listarRegistroUtilizacaoAmbiente(){

        return this.registroUtilizacaoAmbienteRepository.listarRegistroUtilizacaoAmbienteAtivos();

    }

    public RegistroUtilizacaoAmbiente listarRegistroUtilizacaoAmbientePorId(Integer idRegistro){

        return this.registroUtilizacaoAmbienteRepository.obterRegistroUtilizacaoAmbienteAtivoPorId(idRegistro);
    }

    public RegistroUtilizacaoAmbienteDtoResponse salvar(RegistroUtilizacaoAmbienteDtoRequest registroUtilizacaoAmbienteDtoRequest){
        RegistroUtilizacaoAmbiente registroUtilizacaoAmbiente = modelMapper.map(registroUtilizacaoAmbienteDtoRequest, RegistroUtilizacaoAmbiente.class);
        registroUtilizacaoAmbiente.setStatus(1);

        RegistroUtilizacaoAmbiente registroSalvo = this.registroUtilizacaoAmbienteRepository.save(registroUtilizacaoAmbiente);

        return modelMapper.map(registroSalvo, RegistroUtilizacaoAmbienteDtoResponse.class);
    }

    public RegistroUtilizacaoAmbienteDtoResponse atualizar(Integer idRegistro, RegistroUtilizacaoAmbienteDtoRequest registroUtilizacaoAmbienteDtoRequest){
        RegistroUtilizacaoAmbiente registro = this.listarRegistroUtilizacaoAmbientePorId(idRegistro);
        if(registro!= null){
            modelMapper.map(registroUtilizacaoAmbienteDtoRequest, registro);
            RegistroUtilizacaoAmbiente registroTemp = this.registroUtilizacaoAmbienteRepository.save(registro);

            return modelMapper.map(registroTemp,RegistroUtilizacaoAmbienteDtoResponse.class);
        }else{
            return null;
        }

    }

    public void apagar(Integer idRegistro){
        RegistroUtilizacaoAmbiente registro = this.registroUtilizacaoAmbienteRepository.obterRegistroUtilizacaoAmbienteAtivoPorId(idRegistro);

        if(registro != null){
            this.registroUtilizacaoAmbienteRepository.apagadorLogico(idRegistro);
        }else{
            System.out.println("Id não existe no banco de dados.");
        }
    }
}
