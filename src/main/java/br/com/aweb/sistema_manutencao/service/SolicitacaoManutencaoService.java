package br.com.aweb.sistema_manutencao.service;

import br.com.aweb.sistema_manutencao.model.SolicitacaoManutencao;
import br.com.aweb.sistema_manutencao.repository.SolicitacaoManutencaoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SolicitacaoManutencaoService {

    private final SolicitacaoManutencaoRepository repository;

    public SolicitacaoManutencaoService(SolicitacaoManutencaoRepository repository) {
        this.repository = repository;
    }
    public long contarAbertas() {
    return repository.countByFinalizadaFalse();
    }

    public List<SolicitacaoManutencao> listarTodos() {
        return repository.findAllByOrderByDataHoraSolicitacaoDesc();
    }

    public SolicitacaoManutencao salvar(SolicitacaoManutencao solicitacao) {
        return repository.save(solicitacao);
    }

    public void finalizar(Long id, String acaoTomada) {
        SolicitacaoManutencao solicitacao = repository.findById(id).orElseThrow();
        solicitacao.setFinalizada(true);
        solicitacao.setDataHoraEncerramento(LocalDateTime.now());
        solicitacao.setAcaoTomada(acaoTomada);
        repository.save(solicitacao);
    }
}
