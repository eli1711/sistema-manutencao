package br.com.aweb.sistema_manutencao.repository;

import br.com.aweb.sistema_manutencao.model.SolicitacaoManutencao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitacaoManutencaoRepository extends JpaRepository<SolicitacaoManutencao, Long> {

    // Busca todas as solicitações ordenadas por data (mais novas primeiro)
    List<SolicitacaoManutencao> findAllByOrderByDataHoraSolicitacaoDesc();
    long countByFinalizadaFalse();
    
}
