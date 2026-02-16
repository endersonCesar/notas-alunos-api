package com.escola.boletim;

import com.escola.boletim.entity.Aluno;
import com.escola.boletim.entity.Avaliacao;
import com.escola.boletim.repository.AlunoRepository;
import com.escola.boletim.repository.AvaliacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired AlunoRepository alunoRepo;
    @Autowired AvaliacaoRepository avaliacaoRepo;

    @Override
    public void run(String... args) throws Exception {
        if (alunoRepo.count() == 0) {
            alunoRepo.saveAll(List.of(
                new Aluno(null, "João Silva"),
                new Aluno(null, "Maria Souza"),
                new Aluno(null, "Pedro Santos"),
                new Aluno(null, "Ana Costa")
            ));
        }

        if (avaliacaoRepo.count() == 0) {
            avaliacaoRepo.saveAll(List.of(
                new Avaliacao(null, "Prova 1", 5),    
                new Avaliacao(null, "Trabalho", 2),    
                new Avaliacao(null, "Atividade", 1)    
            ));
        }
    }
}