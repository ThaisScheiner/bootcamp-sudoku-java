public class Sudoku {
    private int[][] tabuleiro;
    private boolean[][] fixos;

    public Sudoku(int linhas, int colunas) {
        tabuleiro = new int[linhas][colunas];
        fixos = new boolean[linhas][colunas];
    }

    // Inicializa os números fixos
    public void inicializar(int[][] numerosIniciais) {
        for (int[] info : numerosIniciais) {
            int linha = info[0];
            int coluna = info[1];
            int valor = info[2];
            tabuleiro[linha][coluna] = valor;
            fixos[linha][coluna] = true;
        }
    }

    // Exibe o tabuleiro de forma visual
    public void exibir() {
        System.out.println("\nTabuleiro atual:");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("+-------+-------+-------+");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                System.out.print(tabuleiro[i][j] == 0 ? ". " : tabuleiro[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+\n");
    }

    public boolean colocarNumero(int linha, int coluna, int numero) {
        if (fixos[linha][coluna]) {
            System.out.println("Erro: posição é fixa, não pode ser alterada!");
            return false;
        }
        if (tabuleiro[linha][coluna] != 0) {
            System.out.println("Erro: posição já preenchida!");
            return false;
        }
        tabuleiro[linha][coluna] = numero;
        return true;
    }

    public boolean removerNumero(int linha, int coluna) {
        if (fixos[linha][coluna]) {
            System.out.println("Erro: número fixo, não pode ser removido!");
            return false;
        }
        tabuleiro[linha][coluna] = 0;
        return true;
    }

    public boolean estaCompleto() {
        for (int i = 0; i < tabuleiro.length; i++)
            for (int j = 0; j < tabuleiro[i].length; j++)
                if (tabuleiro[i][j] == 0) return false;
        return true;
    }

    // Verifica erros simples (linha, coluna, bloco)
    public boolean temErro() {
        // Checa linhas
        for (int i = 0; i < 9; i++) {
            boolean[] existe = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int num = tabuleiro[i][j];
                if (num != 0) {
                    if (existe[num]) return true;
                    existe[num] = true;
                }
            }
        }
        // Checa colunas
        for (int j = 0; j < 9; j++) {
            boolean[] existe = new boolean[10];
            for (int i = 0; i < 9; i++) {
                int num = tabuleiro[i][j];
                if (num != 0) {
                    if (existe[num]) return true;
                    existe[num] = true;
                }
            }
        }
        // Checa blocos 3x3
        for (int blocoI = 0; blocoI < 9; blocoI += 3) {
            for (int blocoJ = 0; blocoJ < 9; blocoJ += 3) {
                boolean[] existe = new boolean[10];
                for (int i = blocoI; i < blocoI + 3; i++) {
                    for (int j = blocoJ; j < blocoJ + 3; j++) {
                        int num = tabuleiro[i][j];
                        if (num != 0) {
                            if (existe[num]) return true;
                            existe[num] = true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void limpar() {
        for (int i = 0; i < tabuleiro.length; i++)
            for (int j = 0; j < tabuleiro[i].length; j++)
                if (!fixos[i][j]) tabuleiro[i][j] = 0;
    }
}