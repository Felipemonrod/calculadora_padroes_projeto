package com.calculadora.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.calculadora.converter.NumberConverter;
import com.calculadora.service.MathService;

@RestController
public class MathController {

    @Autowired
    private MathService mathService;

    @GetMapping("/soma/{n1}/{n2}")
    public Double soma(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) {
        return mathService.soma(NumberConverter.toDouble(n1), NumberConverter.toDouble(n2));
    }

    @GetMapping("/subtracao/{n1}/{n2}")
    public Double subtracao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) {
        return mathService.subtracao(NumberConverter.toDouble(n1), NumberConverter.toDouble(n2));
    }

    @GetMapping("/multiplicacao/{n1}/{n2}")
    public Double multiplicacao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) {
        return mathService.multiplicacao(NumberConverter.toDouble(n1), NumberConverter.toDouble(n2));
    }

    @GetMapping("/divisao/{n1}/{n2}")
    public Double divisao(
            @PathVariable(value = "n1") String n1,
            @PathVariable(value = "n2") String n2) {
        return mathService.divisao(NumberConverter.toDouble(n1), NumberConverter.toDouble(n2));
    }

    @GetMapping("/raiz-quadrada/{n1}")
    public Double raizQuadrada(@PathVariable(value = "n1") String n1) {
        return mathService.raizQuadrada(NumberConverter.toDouble(n1));
    }

    @GetMapping("/raiz-cubica/{n1}")
    public Double raizCubica(@PathVariable(value = "n1") String n1) {
        return mathService.raizCubica(NumberConverter.toDouble(n1));
    }

    @GetMapping("/potencia/{base}/{expoente}")
    public Double potencia(
            @PathVariable(value = "base") String base,
            @PathVariable(value = "expoente") String expoente) {
        return mathService.potencia(NumberConverter.toDouble(base), NumberConverter.toDouble(expoente));
    }

    @GetMapping("/decimal-para-binario/{n1}")
    public String decimalParaBinario(@PathVariable(value = "n1") String n1) {
        return mathService.decimalParaBinario(NumberConverter.toDouble(n1));
    }

    @GetMapping("/dez-elevado/{n1}")
    public Double dezElevado(@PathVariable(value = "n1") String n1) {
        return mathService.dezElevado(NumberConverter.toDouble(n1));
    }

    @GetMapping("/fatorial/{n1}")
    public Long fatorial(@PathVariable(value = "n1") String n1) {
        return mathService.fatorial(NumberConverter.toDouble(n1));
    }

    @GetMapping("/pi")
    public Double pi() {
        return mathService.pi();
    }
}
