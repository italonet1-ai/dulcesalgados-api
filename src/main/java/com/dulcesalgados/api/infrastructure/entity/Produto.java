package com.dulcesalgados.api.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "produto")

public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "descricao" ,nullable = false, length = 100)
    private String descricao;
    @Column (name = "categoriaProduto", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private CategoriaProduto categoriaProduto;
    @Column (name = "nomeProduto", nullable = false, length = 100)
    private String nomeProduto;
    @Column (name = "precoUnidade",nullable = false, precision = 10, scale = 2)
    private BigDecimal precoUnidade;
    @Column (name = "estoque",nullable = false)
    private Integer estoque;
    @Column (name = "ativo",nullable = false)
    private Boolean ativo = true;

}
