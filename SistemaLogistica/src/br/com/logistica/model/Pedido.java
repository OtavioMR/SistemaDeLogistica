package br.com.logistica.model;

public class Pedido {
    private int numeroPedido;
    private double peso;
    private String destino;
    private String status;

    public Pedido(int numeroPedido, double peso, String destino, String status) {
        this.numeroPedido = numeroPedido;
        this.peso = peso;
        this.destino = destino;
        this.status = status;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
    
}
