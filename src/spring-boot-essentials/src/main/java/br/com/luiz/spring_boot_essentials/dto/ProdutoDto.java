package br.com.luiz.spring_boot_essentials.dto;


import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProductDto {

    private String nome;
    private BigDecimal preco;
    private Integer quantidade;

}
