package br.com.logistica.model;

public class PedidoEntrega {
    int codigo;
    String cliente;
    String destino;
    double pesoCarga;

    

    public PedidoEntrega(int codigo, String cliente, String destino, double pesoCarga) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.destino = destino;
        this.pesoCarga = pesoCarga;
    }


    public void exibirPedido() {
        System.out.println("Código: " + codigo);
        System.out.println("Cliente: " + cliente);
        System.out.println("Destino: " + destino);
        System.out.println("Peso da carga: " + pesoCarga + " kg");
        System.out.println();
    }
}