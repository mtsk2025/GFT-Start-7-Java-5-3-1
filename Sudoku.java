public class Sudoku {
    public static void main(String[] args) {
        Tabuleiro tabuleiro = new Tabuleiro();
        GerenciadorDeEntrada entrada = new GerenciadorDeEntrada();

        System.out.println("Bem-vindo ao Sudoku!");

        while (!tabuleiro.verificarVitoria()) {
            tabuleiro.exibirTabuleiro();
            
            System.out.println("\nFaça sua jogada.");
            int linha = entrada.obterLinha();
            int coluna = entrada.obterColuna();
            int numero = entrada.obterNumero();

            tabuleiro.colocarNumero(linha, coluna, numero);
        }

        System.out.println("\nParabéns! Você resolveu o Sudoku!");
        tabuleiro.exibirTabuleiro(); // Exibe o tabuleiro final
    }
}