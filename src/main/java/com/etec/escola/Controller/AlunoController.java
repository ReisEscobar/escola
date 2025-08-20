package com.etec.escola.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.etec.escola.Models.Aluno;
import com.etec.escola.Service.AlunoService;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService alunoService;


    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;

    }

    @GetMapping
    public List<Aluno> ListaDeAlunos(){
        return alunoService.buscaraluno();
    }

    @PostMapping
    public Aluno  salvarNovoAluno(@RequestBody Aluno dadosAluno){
        return alunoService.salvaraluno(dadosAluno);
    } 
    
    
}
    

