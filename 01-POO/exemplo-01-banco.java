// Exceçao de dominio perzonalizada
class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

// Classe base abstrata: não pode ser instanciada diretamente com 'new'
abstract class ContaBancaria {
    private final String numero;
    private final String titular;
    protected double saldo; // Visivel apenas para a classe, pacote e subclasse

    public ContaBancaria(String numero, String titular, double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }

        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // Metodo 'final' impede que subclasses burlem a validação padrão de deposito
    public final void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de depósito deve ser positivo");
        }
        this.saldo += valor;
    }

    // Metodo abstracto: cada tipo de conta define sua propia regra de saque
    public abstract void sacar(double valor);

    public double getSaldo() { return this.saldo; }
    public String getTitular() { return this.titular; }
    public String getNumero() { return this.numero; }
}

// Subclasse 1: Conta Corrente com limite de cheque especial
class ContaCorrente extends ContaBancaria {
    private final double limiteChequeEspecial;

    public ContaCorrente(String numero, String titular, double saldoInicial, double limite) {
        super(numero, titular, saldoInicial); // chama o construtor da superclasse
        this.limiteChequeEspecial = limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor inválido");
        if (valor > (this.saldo + this.limiteChequeEspecial)) {
            throw new SaldoInsuficienteException("Limite excedido na Conta Corrente");
        }
        this.saldo -= valor;
    }
}
