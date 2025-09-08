package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.DiasSemAlocacaoDtoRequest;
import com.senac.atividade1.dto.response.DiasSemAlocacaoDtoResponse;
import com.senac.atividade1.entity.DiasSemAlocacao;
import com.senac.atividade1.repository.DiasSemAlocacaoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiasSemAlocacaoService {

    @Autowired
    private ModelMapper modelMapper;

    private final DiasSemAlocacaoRepository diasSemAlocacaoRepository;

    public DiasSemAlocacaoService(DiasSemAlocacaoRepository diasSemAlocacaoRepository) {
        this.diasSemAlocacaoRepository = diasSemAlocacaoRepository;
    }

    public List<DiasSemAlocacao> listarDiasSemAlocacao(){
        return this.diasSemAlocacaoRepository.listarDiasSemAlocacaoAtivos();
    }

    public DiasSemAlocacao listarDiasSemAlocacaoPorId(Integer idDia){
        return this.diasSemAlocacaoRepository.obterDiaSemAlocacaoAtivoPorId(idDia);
    }

    public DiasSemAlocacaoDtoResponse salvar(DiasSemAlocacaoDtoRequest diasSemAlocacaoDtoRequest){
        DiasSemAlocacao diasSemAlocacao = modelMapper.map(diasSemAlocacaoDtoRequest, DiasSemAlocacao.class);
        diasSemAlocacao.setStatus(1);

        DiasSemAlocacao diaSalvo = this.diasSemAlocacaoRepository.save(diasSemAlocacao);

        return modelMapper.map(diaSalvo, DiasSemAlocacaoDtoResponse.class);
    }

    public DiasSemAlocacaoDtoResponse atualizar(Integer idDia, DiasSemAlocacaoDtoRequest diasSemAlocacaoDtoRequest){
        DiasSemAlocacao dia = this.listarDiasSemAlocacaoPorId(idDia);
        if(dia!= null){
            modelMapper.map(diasSemAlocacaoDtoRequest, dia);
            DiasSemAlocacao diaTemp = this.diasSemAlocacaoRepository.save(dia);

            return modelMapper.map(diaTemp,DiasSemAlocacaoDtoResponse.class);
        }else{
            return null;
        }
    }

    public void apagar(Integer idDia){
        DiasSemAlocacao dia = this.listarDiasSemAlocacaoPorId(idDia);
        if (dia != null){
            this.diasSemAlocacaoRepository.apagadorLogico(idDia);
        }else{
            System.out.println("Id não existe no banco de dados.");
        }
    }
}
