import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculadora {

    // Operaciones: cada uma e um metodo
    // Soma
    static double sumar (double a, double b) {

        return a + b;
    }

    // Subtração
    static double subtracao(double a, double b){

        return a - b;
    }

    // Multiplicar
    static double multiplicar (double a, double b){

        return a * b;
    }

    // Dividir
    static double dividir (double a, double b) {

        if (b == 0) {

            throw  new ArithmeticException("Não pode dividir um numero entre 0");
        }
        return a / b;
    }

    // Potencia
    static double potencia (double base, double exponente) {
        return Math.pow(base, exponente);
    }

    static boolean esPar(int numero) {

        return numero % 2 == 0;
    }

    // ---------------- Menu ------------------------
    static void mostrarMenu() {
        System.out.println("""
            
            ===== CALCULADORA JAVA =====
            1. Somar
            2. Substrair
            3. Multiplicar
            4. Dividir
            5. Potencia
            6. É par ou impar?
            0. Sair""");
    }

    static double leerNumero(Scanner teclado, String mensaje) {

        while (true) {
            System.out.print(mensaje);
            try {
                return teclado.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Isso não e um numero valido!!!");
                teclado.next();
            }
        }
    }

    public static  void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;
        int operaciones = 0;

        do {
            mostrarMenu();
            opcion = (int) leerNumero(teclado, "Escolhe uma opcão: ");

            if (opcion >= 1 && opcion <= 5) {

                double a = leerNumero(teclado, "Primeiro numero: ");
                double b = leerNumero(teclado, "Segundo numero: ");

                try {
                    double resultado = switch (opcion) {
                        case 1 -> sumar(a, b);
                        case 2 -> subtracao(a, b);
                        case 3 -> multiplicar(a, b);
                        case 4 -> dividir(a, b);
                        default -> potencia(a, b);
                    };

                    System.out.printf("Resultado:  %.2f%n", resultado);
                    operaciones++;
                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (opcion == 6) {
                int n = (int) leerNumero(teclado, "Escribe un numero entero: ");
                System.out.println(esPar(n) ? "Es PAR" : "Es IMPAR");
                operaciones++;

            } else if (opcion != 0) {
                System.out.println("Opção invalida, Escolhe um numero entre 0 e 6.");
            }
        } while (opcion != 0);
            System.out.println("Operaciones feitas: " + operaciones);
            System.out.println("Hasta pronto");
            teclado.close();

    }

}