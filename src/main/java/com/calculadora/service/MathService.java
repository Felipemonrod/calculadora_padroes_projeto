package com.calculadora.service;

import org.springframework.stereotype.Service;

import com.calculadora.exception.UnsupportedMathOperationException;

@Service
public class MathService {

    public Double soma(Double n1, Double n2) {
        return n1 + n2;
    }

    public Double subtracao(Double n1, Double n2) {
        return n1 - n2;
    }

    public Double multiplicacao(Double n1, Double n2) {
        return n1 * n2;
    }

    public Double divisao(Double n1, Double n2) {
        if (n2 == 0) {
            throw new UnsupportedMathOperationException("Divisão por zero não é permitida.");
        }
        return n1 / n2;
    }

    public Double raizQuadrada(Double n1) {
        if (n1 < 0) {
            throw new UnsupportedMathOperationException(
                    "Raiz quadrada de número negativo não é permitida no conjunto dos reais.");
        }
        return Math.sqrt(n1);
    }

    public Double raizCubica(Double n1) {
        return Math.cbrt(n1);
    }

    public Double potencia(Double base, Double expoente) {
        return Math.pow(base, expoente);
    }

    public String decimalParaBinario(Double n1) {
        if (n1 != Math.floor(n1) || n1 < 0) {
            throw new UnsupportedMathOperationException(
                    "Conversão para binário requer um número inteiro não-negativo.");
        }
        return Long.toBinaryString(n1.longValue());
    }

    public Double dezElevado(Double expoente) {
        return Math.pow(10, expoente);
    }

    public Long fatorial(Double n1) {
        if (n1 < 0 || n1 != Math.floor(n1)) {
            throw new UnsupportedMathOperationException(
                    "Fatorial requer um número inteiro não-negativo.");
        }
        if (n1 > 20) {
            throw new UnsupportedMathOperationException(
                    "Fatorial de números maiores que 20 excede a capacidade de representação.");
        }
        long resultado = 1;
        for (int i = 2; i <= n1.intValue(); i++) {
            resultado *= i;
        }
        return resultado;
    }

    public Double pi() {
        return Math.PI;
    }
}
