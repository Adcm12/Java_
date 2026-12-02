// Contrato de pagamento: quem implementa define COMO pagar
interface MetodoPagamento {
    boolean processar(double valor, String pedidoId);
    String getNome();

    // Metodo 'default' (Java 8+): comportamento padrão reutilizavel
    default void registrarLog(String pedidoId, double valor) {
        System.out.println("[LOG] " + getNome() + " | Pedido: " + pedidoId + " | Valor: " + valor + "R$");
    }
}

// Implementação 1: pagamento instantâneo via PIX
class PagamentoPix implements MetodoPagamento {
    @Override
    public boolean processar(double valor, String pedidoId) {
        registrarLog(pedidoId, valor);
        System.out.println("QR Code PIX gerado e liquidado instantaneamente.");
        return valor > 0;
    }

    @Override
    public String getNome() { return "PIX Instantâneo"; }
}

// Implementação 2: pagamento parcelado no cartão
class PagamentoCartao implements MetodoPagamento {
    private final int parcelas;

    public PagamentoCartao(int parcelas) {
        this.parcelas = parcelas;
    }

    @Override
    public boolean processar(double valor, String pedidoId) {
        registrarLog(pedidoId, valor);
        System.out.println("Autorizado cartão em " + parcelas + "x no gateway...");
        // Regra de negócio: recusa valores acima do limite do gateway
        return valor <= 10000.0;
    }

    @Override
    public String getNome() { return "Cartão de Crédito"; }
}

// Serviço desacoplado: depende apenas da abstraçao (interface)
class CheckoutService {
    // O parametro 'metodo' permite trocar PIX/Cartão sem alterar este serviço
    public void finalizarCompra(String pedidoId, double total, MetodoPagamento metodo) {
        boolean aprovado = metodo.processar(total, pedidoId);
        System.out.println(aprovado ? "Compra aprovada" : "Compra recusada");
    }
}
