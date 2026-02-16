package com.escola.boletim.repository;

import com.escola.boletim.entity.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    // Busca uma nota específica de um aluno em uma avaliação
    Optional<Nota> findByAlunoIdAndAvaliacaoId(Long alunoId, Long avaliacaoId);
}