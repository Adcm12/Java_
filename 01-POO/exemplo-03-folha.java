// Enum rico com comportamento encapsulado
enum NivelCargo {
    JUNIOR(0.05),
    PLENO(0.10),
    SENIOR(0.18);

    // Cada constante do enum carrega seu próprio percentual de bônus
    private final double porcentualBonus;

    NivelCargo(double porcentualBonus) {
        this.porcentualBonus = porcentualBonus;
    }

    public double calcularBonus(double salarioBase) {
        return salarioBase * this.porcentualBonus;
    }
}

class Funcionario {

    // Atributo 'static': pertence à classe, compartilhado por todas as instâncias
    private static int totalFuncionarios = 0;

    private final int matricula;
    private final String nome;
    private double salarioBase;
    private NivelCargo nivel;

    public Funcionario(String nome, double salarioBase, NivelCargo nivel) {
        // '++totalFuncionarios' incrementa o contador global e gera a matrícula
        this.matricula = ++totalFuncionarios;
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.nivel = nivel;
    }

    // Remuneração = salário base + bônus definido pelo NivelCargo
    public double calcularRemuneracaoTotal() {
        return this.salarioBase + this.nivel.calcularBonus(this.salarioBase);
    }

    // Metodo 'static': pode ser chamado sem instanciar Funcionario
    public static int getTotalFuncionarios() {
        return totalFuncionarios;
    }

    @Override
    public String toString() {
        return "Func # " + matricula + " - " + nome + " (" + nivel + "): R$ " + calcularRemuneracaoTotal();
    }
}
