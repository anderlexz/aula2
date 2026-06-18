package com.example.aula2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HtmlDireitoController {

    @GetMapping("/html-direto")
    @ResponseBody
    public String htmlDireto() {

        return "<h1>HTML Direto</h1>"
                + "<p>Esta resposta foi criada dentro do controller.</p>"
                + "<ul>"
                + "<li>Java</li>"
                + "<li>Spring Boot</li>"
                + "<li>Web</li>"
                + "</ul>";
    }
}
