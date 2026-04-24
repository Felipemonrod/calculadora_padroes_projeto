package com.calculadora.converter;

import com.calculadora.exception.UnsupportedMathOperationException;

public class NumberConverter {

    public static Double toDouble(String strNumber) {
        if (strNumber == null) {
            throw new UnsupportedMathOperationException("Parâmetro inválido: valor nulo não é permitido.");
        }
        String number = strNumber.replaceAll(",", ".");
        if (!isNumeric(number)) {
            throw new UnsupportedMathOperationException(
                    "Parâmetro inválido: [" + strNumber + "] não é um número válido.");
        }
        return Double.parseDouble(number);
    }

    public static boolean isNumeric(String strNumber) {
        if (strNumber == null) return false;
        String number = strNumber.replaceAll(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
