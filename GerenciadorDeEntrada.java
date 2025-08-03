import java.util.Scanner;

public class GerenciadorDeEntrada {
    private Scanner scanner;

    public GerenciadorDeEntrada() {
        this.scanner = new Scanner(System.in);
    }

    public int obterLinha() {
        int linha;
        while (true) {
            System.out.print("Digite a linha (1-9): ");
            try {
                linha = Integer.parseInt(scanner.nextLine());
                if (linha >= 1 && linha <= 9) {
                    return linha - 1; // Ajusta para o índice da matriz (0-8)
                } else {
                    System.out.println("Entrada inválida. Por favor, digite um número entre 1 e 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }
        }
    }

    public int obterColuna() {
        int coluna;
        while (true) {
            System.out.print("Digite a coluna (1-9): ");
            try {
                coluna = Integer.parseInt(scanner.nextLine());
                if (coluna >= 1 && coluna <= 9) {
                    return coluna - 1; // Ajusta para o índice da matriz (0-8)
                } else {
                    System.out.println("Entrada inválida. Por favor, digite um número entre 1 e 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }
        }
    }

    public int obterNumero() {
        int numero;
        while (true) {
            System.out.print("Digite o número a ser inserido (1-9): ");
            try {
                numero = Integer.parseInt(scanner.nextLine());
                if (numero >= 1 && numero <= 9) {
                    return numero;
                } else {
                    System.out.println("Entrada inválida. Por favor, digite um número entre 1 e 9.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }
        }
    }
}