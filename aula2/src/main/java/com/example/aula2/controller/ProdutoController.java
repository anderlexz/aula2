package com.example.aula2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProdutoController {

    @GetMapping("/produtos")
    @ResponseBody
    public String produtos() {
        return "Área principal de produtos.";
    }

    @GetMapping("/produtos/cadastrar")
    @ResponseBody
    public String cadastrar() {
        return "Esta rota seria responsável pelo cadastro de produtos.";
    }

    @GetMapping("/produtos/listar")
    @ResponseBody
    public String listar() {
        return "Esta rota seria responsável por listar os produtos cadastrados.";
    }

    @GetMapping("/produtos/detalhes")
    @ResponseBody
    public String detalhes() {
        return "Esta rota seria responsável por exibir os detalhes de um produto.";
    }
}