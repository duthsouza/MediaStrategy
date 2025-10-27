package br.padroes.strategy.app;

import br.padroes.strategy.model.Disciplina;
import br.padroes.strategy.strategy.Aritmetica;
import br.padroes.strategy.strategy.Geometrica;
import br.padroes.strategy.strategy.MediaStrategy;



public class Main {
    public static void main(String[] args) {
        // média aritmética
        MediaStrategy estrategia = new Aritmetica();
        Disciplina d1 = new Disciplina(estrategia);
        d1.setNome("Engenharia de Software");
        d1.setP1(10);
        d1.setP2(4);
        d1.calcularMedia();
        System.out.println("=== Média Aritmética ===");
        System.out.println(d1);

        // média geometrica
        d1.setEstrategia(new Geometrica());
        d1.calcularMedia();
        System.out.println("\n=== MÉDIA GEOMÉTRICA ===");
        System.out.println(d1);
    }
}
