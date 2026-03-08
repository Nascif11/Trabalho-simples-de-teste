package com.Trabalho.teste.demo.src.main.test;
import com.Trabalho.teste.demo.src.main.Classe;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ClasseTest {

    Classe classe = new Classe();
    @Test
    public void testeApostaValida() {

        List<Integer> aposta = Arrays.asList(10, 20, 30, 40, 50, 60);

        double resultado = classe.metodo(aposta, 1000);

        assertTrue(resultado == 0.0 ||
                resultado == 50.0 ||
                resultado == 200.0 ||
                resultado == 1000.0);
    }
    @Test
    public void testeNumeroInvalido() {

        List<Integer> aposta = Arrays.asList(10, 20, 30, 40, 50, 61);

        double resultado = classe.metodo(aposta, 1000);

        assertEquals(0.0, resultado);
    }


    @Test
    public void testeNumeroRepetido() {

        List<Integer> aposta = Arrays.asList(10, 10, 20, 30, 40, 50);

        double resultado = classe.metodo(aposta, 1000);

        assertEquals(0.0, resultado);
    }

    @Test
    public void testeMenosNumeros() {

        List<Integer> aposta = Arrays.asList(10, 20, 30);

        double resultado = classe.metodo(aposta, 1000);

        assertEquals(0.0, resultado);
    }

    // Teste 5 - Mais de 15 números
    @Test
    public void testeMaisNumeros() {

        List<Integer> aposta = Arrays.asList(
                1,2,3,4,5,6,7,8,9,10,
                11,12,13,14,15,16
        );

        double resultado = classe.metodo(aposta, 1000);

        assertEquals(0.0, resultado);
    }

}