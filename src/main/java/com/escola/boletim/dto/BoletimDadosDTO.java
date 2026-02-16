package com.escola.boletim.dto;

import com.escola.boletim.entity.Aluno;
import com.escola.boletim.entity.Avaliacao;
import java.util.List;

public record BoletimDadosDTO(
    List<Aluno> alunos, 
    List<Avaliacao> avaliacoes, 
    List<NotaDTO> notas
) {}