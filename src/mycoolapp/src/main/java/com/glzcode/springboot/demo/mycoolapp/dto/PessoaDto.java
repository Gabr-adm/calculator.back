package com.glzcode.springboot.demo.mycoolapp.dto;

//import jakarta.persistence.Entity;
//import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
//@Entity
//@Table(name = "pessoas")
public class PessoaDto {

    private String nome;
    private Integer idade;

}
