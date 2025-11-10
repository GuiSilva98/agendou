package com.agendoutech.agendou.infrastructure.controller;

import com.agendoutech.agendou.infrastructure.provider.viacep.ViaCepProvider;
import com.agendoutech.agendou.infrastructure.provider.viacep.dto.ViaCepDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1")
public class CepController {

    private final ViaCepProvider viaCepProvider;

    @GetMapping("/cep/{cep}")
    public ViaCepDTO getAddressfromCep(@PathVariable final String cep) {
        return viaCepProvider.getByAddress(cep);
    }
}
