package br.edu.solid;

public class Application {

    public static void main(String[] args) {
        Pedido pedido = new Pedido("Ana", 1200.00, "VIP");

        EstrategiaDesconto estrategia = new DescontoVIP();
        DescontoService descontoService = new DescontoService(estrategia);
        NotificacaoService notificacaoService = new EmailNotificacaoService();
        PedidoService pedidoService = new PedidoService(descontoService, notificacaoService);

        pedidoService.fecharPedido(pedido);
    }
}
