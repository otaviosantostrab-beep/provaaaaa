package com.senac.calcularetangulo.controller;

import com.senac.calcularetangulo.dto.RetanguloDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/retangulo")
public class RetanguloController {

    @PostMapping("/calcular")
    public double calcularArea(@RequestBody RetanguloDTO retangulo) {
        return retangulo.getBase() * retangulo.getAltura();
    }
}
