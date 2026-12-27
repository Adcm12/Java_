import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    // Operações: cada uma é um método
    // Soma
    static double somar(double a, double b) {

        return a + b;
    }

    // Subtração
    static double subtracao(double a, double b) {

        return a - b;
    }

    // Multiplicar
    static double multiplicar(double a, double b) {

        return a * b;
    }

    // Dividir
    static double dividir(double a, double b) {

        if (b == 0) {

            throw new ArithmeticException("Não pode dividir um número por 0");
        }
        return a / b;
    }

    // Potência
    static double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    static boolean ehPar(int numero) {

        return numero % 2 == 0;
    }

    // ---------------- Menu ------------------------
    static void mostrarMenu() {
        System.out.println("""
            
            ===== CALCULADORA JAVA =====
            1. Somar
            2. Subtrair
            3. Multiplicar
            4. Dividir
            5. Potência
            6. É par ou ímpar?
            0. Sair""");
    }

    static double lerNumero(Scanner teclado, String mensagem) {

        while (true) {
            System.out.print(mensagem);
            try {
                return teclado.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Isso não é um número válido!!!");
                teclado.next();
            }
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao;
        int operacoes = 0;

        do {
            mostrarMenu();
            opcao = (int) lerNumero(teclado, "Escolha uma opção: ");

            if (opcao >= 1 && opcao <= 5) {

                double a = lerNumero(teclado, "Primeiro número: ");
                double b = lerNumero(teclado, "Segundo número: ");

                try {
                    double resultado = switch (opcao) {
                        case 1 -> somar(a, b);
                        case 2 -> subtracao(a, b);
                        case 3 -> multiplicar(a, b);
                        case 4 -> dividir(a, b);
                        default -> potencia(a, b);
                    };

                    System.out.printf("Resultado:  %.2f%n", resultado);
                    operacoes++;
                } catch (ArithmeticException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            } else if (opcao == 6) {
                int n = (int) lerNumero(teclado, "Digite um número inteiro: ");
                System.out.println(ehPar(n) ? "É PAR" : "É ÍMPAR");
                operacoes++;

            } else if (opcao != 0) {
                System.out.println("Opção inválida. Escolha um número entre 0 e 6.");
            }
        } while (opcao != 0);
        System.out.println("Operações feitas: " + operacoes);
        System.out.println("Até logo!");
        teclado.close();

    }

}
