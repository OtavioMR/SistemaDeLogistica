package br.com.logistica.model;

public class Estoque {
    private int quantidade;

    public void adicionar(int qtd){
        quantidade +=qtd;
    }

    public int consultarQuantidade(){
        return quantidade;
    }
}
