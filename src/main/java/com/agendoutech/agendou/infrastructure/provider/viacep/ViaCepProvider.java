package com.agendoutech.agendou.infrastructure.provider.viacep;

import com.agendoutech.agendou.infrastructure.provider.viacep.dto.ViaCepDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepProvider {

    @GetMapping("/{cep}/json/")
    ViaCepDTO getByAddress(@PathVariable String cep);
}
