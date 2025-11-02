package com.ejemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTest {

    @Test
    void testSuma() {
        var calc = new Calculadora();
        assertEquals(5, calc.sumar(2, 3));
    }

    @Test
    void testResta() {
        var calc = new Calculadora();
        assertEquals(1, calc.restar(3, 2));
    }

    @Test
    void testMultiplicacion() {
        var calc = new Calculadora();
        assertEquals(12, calc.multiplicar(3, 4));
    }

    @Test
    void testDivision() {
        var calc = new Calculadora();
        assertEquals(5, calc.dividir(10, 2));
    }

    @Test
    void testDivisionPorCero() {
        var calc = new Calculadora();
        assertThrows(ArithmeticException.class, () -> calc.dividir(10, 0));
    }
}
