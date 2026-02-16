package com.escola.boletim.service;

import com.escola.boletim.dto.BoletimDadosDTO;
import com.escola.boletim.dto.NotaDTO;
import com.escola.boletim.entity.Nota;
import com.escola.boletim.repository.AlunoRepository;
import com.escola.boletim.repository.AvaliacaoRepository;
import com.escola.boletim.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BoletimService {

    @Autowired private AlunoRepository alunoRepo;
    @Autowired private AvaliacaoRepository avaliacaoRepo;
    @Autowired private NotaRepository notaRepo;

    // Busca todos os dados necessários para montar a tela
    public BoletimDadosDTO buscarDados() {
        List<NotaDTO> notasDTO = notaRepo.findAll().stream()
            .map(n -> new NotaDTO(n.getAluno().getId(), n.getAvaliacao().getId(), n.getValor()))
            .toList();
        
        return new BoletimDadosDTO(
            alunoRepo.findAll(), 
            avaliacaoRepo.findAll(), 
            notasDTO
        );
    }

    // Salva as notas em lote
    @Transactional
    public void salvarLote(List<NotaDTO> dtos) {
        for (NotaDTO dto : dtos) {
            // Se a nota vier vazia, ignora
            if (dto.valor() == null) continue;

            // Busca se já existe nota para esse aluno nessa avaliação
            Optional<Nota> notaExistente = notaRepo.findByAlunoIdAndAvaliacaoId(dto.alunoId(), dto.avaliacaoId());

            if (notaExistente.isPresent()) {
                // Se existe, atualiza
                notaExistente.get().setValor(dto.valor());
                notaRepo.save(notaExistente.get());
            } else {
                // Se não existe, cria nova
                Nota novaNota = new Nota();
                novaNota.setAluno(alunoRepo.findById(dto.alunoId()).orElseThrow());
                novaNota.setAvaliacao(avaliacaoRepo.findById(dto.avaliacaoId()).orElseThrow());
                novaNota.setValor(dto.valor());
                notaRepo.save(novaNota);
            }
        }
    }
}