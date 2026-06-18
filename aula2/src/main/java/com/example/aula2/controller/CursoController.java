package com.example.aula2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CursoController {

    @GetMapping("/curso")
    @ResponseBody
    public String curso() {
        return "Curso: Java Web com Spring Boot";
    }

    @GetMapping("/curso/conteudo")
    @ResponseBody
    public String conteudo() {
        return """
                Conteúdo:
                - Java
                - Spring Boot
                - Banco de Dados
                """;
    }

    @GetMapping("/curso/carga-horaria")
    @ResponseBody
    public String cargaHoraria() {
        return "Carga horária: 80 horas";
    }

    @GetMapping("/curso/pagina")
    public String paginaCurso() {
        return "pagina-curso";
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }
}
