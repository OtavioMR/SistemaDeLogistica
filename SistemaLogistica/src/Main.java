// import br.com.logistica.model.Caminhao;
import br.com.logistica.model.PedidoEntrega;

public class Main {
    public static void main(String[] args) throws Exception {
        // Caminhao caminhao1 = new Caminhao(1, "ABC-1234", (double)12000);

        // caminhao1.iniciarEntrega();

        PedidoEntrega pedido1 = new PedidoEntrega(1, "Mercado Fatec Cotia", "Cotia", 250);

        PedidoEntrega pedido2 = new PedidoEntrega(2, "Loja 3 Semestre", "Sala Seriema", 125);

        pedido1.exibirPedido();
        pedido2.exibirPedido();
    }
}
