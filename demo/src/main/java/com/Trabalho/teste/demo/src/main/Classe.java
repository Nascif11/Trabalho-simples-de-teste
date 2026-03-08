package com.Trabalho.teste.demo.src.main;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Classe {

    public double metodo(List<Integer> num, double valor) {

        List<Integer> list = new ArrayList<>();


        for (Integer n : num) {

            if (n < 1 || n > 60) {
                return 0.0;
            }

            if (list.contains(n)) {
                return 0.0;
            }

            list.add(n);
        }
        if (list.size() < 6 || list.size() > 15) {
            return 0.0;
        }

        Random random = new Random();
        List<Integer> sorteio = new ArrayList<>();
        while (sorteio.size() < 6) {

            int s = random.nextInt(60) + 1;

            if (!sorteio.contains(s)) {
                sorteio.add(s);
            }
        }

        int tot = 0;
        for (Integer i : list) {
            if (sorteio.contains(i)) {
                tot++;
            }
        }
        if (tot == 6) {
            return valor;
        } else if (tot == 5) {
            return valor * 0.2;
        } else if (tot == 4) {
            return valor * 0.05;
        }

        return 0.0;
    }
}