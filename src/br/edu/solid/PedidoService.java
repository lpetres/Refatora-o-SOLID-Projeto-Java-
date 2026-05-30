package br.edu.solid;

public class PedidoService {

    private DescontoService descontoService;
    private NotificacaoService notificacaoService;

    public PedidoService(DescontoService descontoService, NotificacaoService notificacaoService) {
        this.descontoService = descontoService;
        this.notificacaoService = notificacaoService;
    }

    public void fecharPedido(Pedido pedido) {
        double valorFinal = descontoService.calcularValorFinal(pedido.getValor());

        System.out.println("Pedido fechado para: " + pedido.getCliente());
        System.out.println("Valor original: R$ " + pedido.getValor());
        System.out.println("Valor final: R$ " + valorFinal);

        notificacaoService.notificar(
                pedido.getCliente(),
                "Seu pedido foi fechado no valor de R$ " + valorFinal
        );
    }
}
