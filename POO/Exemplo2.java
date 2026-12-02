// Contrato de pagamento

public interface MetodoPagamento {
    boolean procesar (double valor, String pedidoId);
    String getNome();

    // Metodo 'default' (Java 8+): comportamento padrão reutilizavel
    default void registrarLog(String pedidoId, double valor) {
        System.out.println("[LOG] " + getNome() + " | Pedido: " + pedidoId + " | Valor: " + valor + "R$");
    }
}

public class PagamentoPix implements MetodoPagamento {
    @Override
    public boolean procesar (double valor, String pedidoId) {
        registrarLog(pedidoId, valor);
        System.out.println("QR Code PIX gerado e liquidado instantaneamente.");
        return valor > 0;
    }

    @Override
    public  String getNome() {return "PIX Instantâneo";}
}

public class PagamentoCartao implements MetodoPagamento {
    private final int parcelas;

    public PagamentoCartao(int parcelas) {
        this.parcelas = parcelas;
    }

    @Override
    public boolean procesar (double valor, String pedidoId) {
        registrarLog(pedidoId, valor);
        System.out.println("Autorizado cartão em " + parcelas + "x no gateway...");
        return valor <= 10000.0;
    }

    @Override
    public String getNome() {return "Cartão de Crédito";}
}

// Serviço desacoplado: depende apenas da abstraçao (interface)

public class CheckoutService {
    public void finalizarComprar(String pedidoId, double total, MetodoPagamento) {
        boolean aprovado = metodo.processar(total, pedidoId);
        System.out.println(aprovado ? "Compra aprovada" : "Compra recusada");
    }
}