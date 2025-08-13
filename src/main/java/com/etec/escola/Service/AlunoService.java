package com.etec.escola.Service;

import com.etec.escola.Interface.AlunoRepository;
import com.etec.escola.Models.Aluno;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> buscaraluno() {
        return alunoRepository.findAll();
    }

    public Aluno salvaraluno(Aluno aluno) {
        return alunoRepository.save(aluno);

    }

    public Aluno buscarlunoId(Long id) {
        return alunoRepository.findById(id).orElse(null);
    }

    public void deletarAluno(Long id) {
        alunoRepository.deleteById(id);
    }
}
