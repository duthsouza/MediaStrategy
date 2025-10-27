package br.padroes.strategy.model;

import br.padroes.strategy.strategy.MediaStrategy;


public class Disciplina {
    private String Nome;
    private double p1;
    private double p2;
    private double media;
    private String situacao;
    private MediaStrategy estrategia;

    public Disciplina(MediaStrategy estrategia){
        this.estrategia = estrategia;
    }
    public void setNome(String nome){this.Nome = nome;}
    public void setP1(double p1){this.p1 = p1;}
    public void setP2(double p2){this.p2 = p2;}
    public double getP1(){return p1;}
    public double getP2(){return p2;}
    public double getMedia(){return media;}
    public String getSituacao(){return situacao;}

    public void setEstrategia(MediaStrategy estrategia){
        this.estrategia = estrategia;
    }

    public void calcularMedia(){
        this.media = estrategia.calcularMedia(p1, p2);
        this.situacao = estrategia.verificarSituacao(media);
    }
    @Override
    public String toString(){
        return String.format("Disciplina: %s | P1: %.2f | P2: %.2f | Media %.2f | Situação: %s", Nome, p1, p2, media, situacao);
    }
}
