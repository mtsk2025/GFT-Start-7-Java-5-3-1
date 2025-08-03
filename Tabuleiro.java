public class Tabuleiro {
    private int[][] tabuleiro;
    private boolean[][] predefinido;

    public Tabuleiro() {
        // Exemplo de um tabuleiro de Sudoku parcialmente preenchido
        this.tabuleiro = new int[][] {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        this.predefinido = new boolean[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (tabuleiro[i][j] != 0) {
                    predefinido[i][j] = true;
                }
            }
        }
    }

    public void exibirTabuleiro() {
        System.out.println("  1 2 3   4 5 6   7 8 9");
        System.out.println("-------------------------");
        for (int i = 0; i < 9; i++) {
            System.out.print((i + 1) + "|");
            for (int j = 0; j < 9; j++) {
                System.out.print(tabuleiro[i][j] == 0 ? " " : tabuleiro[i][j]);
                System.out.print(" ");
                if ((j + 1) % 3 == 0) {
                    System.out.print("| ");
                }
            }
            System.out.println();
            if ((i + 1) % 3 == 0 && i < 8) {
                System.out.println("  -------------------------");
            }
        }
        System.out.println("-------------------------");
    }

    public boolean validarMovimento(int linha, int coluna, int numero) {
        // Verifica a linha
        for (int j = 0; j < 9; j++) {
            if (tabuleiro[linha][j] == numero) {
                return false;
            }
        }
        // Verifica a coluna
        for (int i = 0; i < 9; i++) {
            if (tabuleiro[i][coluna] == numero) {
                return false;
            }
        }
        // Verifica o bloco 3x3
        int inicioLinhaBloco = linha - linha % 3;
        int inicioColunaBloco = coluna - coluna % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tabuleiro[inicioLinhaBloco + i][inicioColunaBloco + j] == numero) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean colocarNumero(int linha, int coluna, int numero) {
        if (predefinido[linha][coluna]) {
            System.out.println("Erro: Esta célula já estava preenchida e não pode ser alterada.");
            return false;
        }

        if (validarMovimento(linha, coluna, numero)) {
            tabuleiro[linha][coluna] = numero;
            return true;
        } else {
            System.out.println("Erro: Movimento inválido! O número " + numero + " não pode ser colocado aqui.");
            return false;
        }
    }

    public boolean verificarVitoria() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (tabuleiro[i][j] == 0) {
                    return false; // Ainda existem células vazias
                }
            }
        }
        return true; // Tabuleiro completo
    }
}