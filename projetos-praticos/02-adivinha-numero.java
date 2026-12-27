import java.util.Scanner;

public class AdivinhaONumero {

    static int escolherMaximo(int nivel) {
        return switch (nivel) {
            case 1 -> 10;
            case 2 -> 50;
            default -> 100;
        };
    }

    static int escolherTentativas(int nivel) {
        return switch (nivel) {
            case 1 -> 4;
            case 2 -> 7;
            default -> 10;
        };
    }

    static String darDica(int tentativa, int segredo, int maximo) {
        String direcao = (tentativa < segredo) ? "Mais ALTO" : "Mais BAIXO";
        int distancia = Math.abs(tentativa - segredo);
        String temperatura;

        if (distancia <= maximo / 10) {
            temperatura = "(QUENTE!)";
        } else if (distancia <= maximo / 4) {
            temperatura = "(Morno)";
        } else {
            temperatura = "(Frio)";
        }
        return direcao + "  " + temperatura;
    }

    static void mostrarHistorico(int[] historico, int quantidade) {
        System.out.print("Suas tentativas: ");
        for (int i = 0; i < quantidade; i++) {
            System.out.print(historico[i] + (i < quantidade - 1 ? ", " : ""));
        }
        System.out.println();
    }

    static String classificar(int usados, int permitidos) {
        double porcentagem = (double) usados / permitidos;
        if (porcentagem <= 0.4) {
            return "GÊNIO";
        } else if (porcentagem <= 0.7) {
            return "MUITO BEM";
        } else {
            return "NO LIMITE!";
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Como você se chama? ");
        String nome = teclado.nextLine().trim();
        if (nome.isEmpty()) {
            nome = "Jogador";
        }
        System.out.println("Olá, " + nome.toUpperCase() + "!");

        int[] melhorPontuacao = new int[3];
        String outraVez;
        int partidas = 0;
        int vitorias = 0;

        do {
            System.out.println();
            System.out.println("Nível: 1) Fácil (1-10)  2) Médio (1-50)  3) Difícil (1-100)");
            System.out.print("Escolha o nível: ");
            int nivel = teclado.nextInt();
            if (nivel < 1 || nivel > 3) {
                nivel = 2;
                System.out.println("Nível inválido, será usado o Médio.");
            }

            int maximo = escolherMaximo(nivel);
            int permitidos = escolherTentativas(nivel);
            int segredo = (int) (Math.random() * maximo) + 1;
            int[] historico = new int[permitidos];
            int usados = 0;
            boolean acertou = false;

            System.out.println("Pensei em um número de 1 a " + maximo
                    + ". Você tem " + permitidos + " tentativas.");

            while (usados < permitidos && !acertou) {
                System.out.print("Tentativa " + (usados + 1) + ": ");
                int tentativa = teclado.nextInt();
                historico[usados] = tentativa;
                usados++;

                if (tentativa == segredo) {
                    acertou = true;
                } else {
                    System.out.println(darDica(tentativa, segredo, maximo));
                }
            }

            partidas++;
            if (acertou) {
                vitorias++;
                System.out.println("CORRETO! Você conseguiu em " + usados + " tentativas. "
                        + "Classificação: " + classificar(usados, permitidos));

                int indice = nivel - 1;
                if (melhorPontuacao[indice] == 0 || usados < melhorPontuacao[indice]) {
                    melhorPontuacao[indice] = usados;
                    System.out.println("NOVO RECORDE neste nível!");
                }
            } else {
                System.out.println("Você perdeu. O número era " + segredo + ".");
            }
            mostrarHistorico(historico, usados);

            System.out.print("Jogar de novo? (s/n): ");
            outraVez = teclado.next();
        } while (outraVez.equalsIgnoreCase("s"));

        System.out.println();
        System.out.println("===== RESUMO =====");
        System.out.println("Partidas: " + partidas + " | Vitórias: " + vitorias);
        String[] nomesNivel = {"Fácil", "Médio", "Difícil"};
        for (int i = 0; i < melhorPontuacao.length; i++) {
            String recorde = (melhorPontuacao[i] == 0) ? "sem recorde" : melhorPontuacao[i] + " tentativas";
            System.out.println("Melhor em " + nomesNivel[i] + ": " + recorde);
        }
        System.out.println("Obrigado por jogar, " + nome + "!");
        teclado.close();
    }
}
