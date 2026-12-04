package com.glzcode.springboot.demo.mycoolapp.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @PostMapping
    public String save(@RequestBody PessoaDto pessoa) {
        System.out.println("Nome: " + pessoa.nome() + " | Idade: " + pessoa.idade());
        return "Usuário Salvo com sucesso!";
    }

    @GetMapping("/workout")
    public String getDailyWorkout(){
        return "Bem-vindo!";
    }

}
    record PessoaDto(String nome, int idade){}
