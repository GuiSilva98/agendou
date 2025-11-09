package com.agendoutech.agendou.infrastructure.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class CepController {

    @GetMapping("/cep/{cep}")
    public String getAddressfromCep(@PathVariable final String cep) {
        return "CEP endpoint is working!";
    }
}
