package com.senac.atividade1.service;

import com.senac.atividade1.dto.request.PlanejamentoAlocacaoDtoRequest;
import com.senac.atividade1.dto.response.PlanejamentoAlocacaoDtoResponse;
import com.senac.atividade1.entity.PlanejamentoAlocacao;
import com.senac.atividade1.repository.PlanejamentoAlocacaoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanejamentoAlocacaoService {

    @Autowired
    private ModelMapper modelMapper;

    private final PlanejamentoAlocacaoRepository planejamentoAlocacaoRepository;

    public PlanejamentoAlocacaoService(PlanejamentoAlocacaoRepository planejamentoAlocacaoRepository) {
        this.planejamentoAlocacaoRepository = planejamentoAlocacaoRepository;
    }

    public List<PlanejamentoAlocacao> listarPlanejamentoAlocacao() {
        return this.planejamentoAlocacaoRepository.listarPlanejamentoAlocacaoAtivos();
    }

    public PlanejamentoAlocacao listarPlanejamentoAlocacaoPorId(Integer idPlanejamento) {
        return this.planejamentoAlocacaoRepository.obterPlanejamentoAlocacaoAtivoPorId(idPlanejamento);
    }

    public PlanejamentoAlocacaoDtoResponse salvar(PlanejamentoAlocacaoDtoRequest planejamentoAlocacaoDtoRequest) {
        PlanejamentoAlocacao planejamento = modelMapper.map(planejamentoAlocacaoDtoRequest, PlanejamentoAlocacao.class);
        planejamento.setStatus(1);

        PlanejamentoAlocacao planejamentoSalvo = this.planejamentoAlocacaoRepository.save(planejamento);

        return modelMapper.map(planejamentoSalvo, PlanejamentoAlocacaoDtoResponse.class);

    }

    public PlanejamentoAlocacaoDtoResponse atualizar(Integer idPlanejamento, PlanejamentoAlocacaoDtoRequest planejamentoAlocacaoDtoRequest) {
        PlanejamentoAlocacao planejamento = this.listarPlanejamentoAlocacaoPorId(idPlanejamento);
        if (planejamento != null) {
            modelMapper.map(planejamentoAlocacaoDtoRequest, planejamento);
            PlanejamentoAlocacao planejamentoTemp = this.planejamentoAlocacaoRepository.save(planejamento);

            return modelMapper.map(planejamentoTemp, PlanejamentoAlocacaoDtoResponse.class);
        } else {
            return null;
        }
    }

    public void apagar(Integer idPlanejamento) {
        PlanejamentoAlocacao planejamentoAlocacao = this.listarPlanejamentoAlocacaoPorId(idPlanejamento);
        if (planejamentoAlocacao != null) {
            this.planejamentoAlocacaoRepository.apagadorLogico(idPlanejamento);
        } else {
            System.out.println("Id não existe no banco de dados.");
        }
    }
}

