package br.com.logistica.model;

public class Caminhao {
    private int id;
    private String placa;
    private double capacidadeCarga;

    public Caminhao(int id, String placa, double capacidadeCarga){
        this.id = id;
        this.placa = placa;
        this.capacidadeCarga = capacidadeCarga;

    }

    public void iniciarEntrega(){
        System.out.println("Entrega iniciada.");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    
}
