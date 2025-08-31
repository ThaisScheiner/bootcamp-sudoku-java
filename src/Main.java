import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sudoku jogo = new Sudoku(9, 9);

        // Inicializa números passados por args
        int[][] numerosIniciais = new int[args.length][3];
        for (int i = 0; i < args.length; i++) {
            String[] partes = args[i].split(",");
            numerosIniciais[i][0] = Integer.parseInt(partes[0]);
            numerosIniciais[i][1] = Integer.parseInt(partes[1]);
            numerosIniciais[i][2] = Integer.parseInt(partes[2]);
        }
        jogo.inicializar(numerosIniciais);

        boolean rodando = true;
        while (rodando) {
            System.out.println("1. Iniciar jogo | 2. Colocar número | 3. Remover número | 4. Verificar jogo | 5. Status | 6. Limpar | 7. Finalizar");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> jogo.exibir();
                case 2 -> {
                    System.out.print("Número: "); int num = sc.nextInt();
                    System.out.print("Linha (0-8): "); int l = sc.nextInt();
                    System.out.print("Coluna (0-8): "); int c = sc.nextInt();
                    jogo.colocarNumero(l, c, num);
                }
                case 3 -> {
                    System.out.print("Linha (0-8): "); int l = sc.nextInt();
                    System.out.print("Coluna (0-8): "); int c = sc.nextInt();
                    jogo.removerNumero(l, c);
                }
                case 4 -> jogo.exibir();
                case 5 -> {
                    System.out.println("Completo? " + jogo.estaCompleto());
                    System.out.println("Erros? " + jogo.temErro());
                }
                case 6 -> jogo.limpar();
                case 7 -> {
                    if (jogo.estaCompleto() && !jogo.temErro()) {
                        System.out.println("Parabéns! Jogo finalizado corretamente!");
                        rodando = false;
                    } else {
                        System.out.println("O jogo não está completo ou contém erros.");
                    }
                }
                default -> System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}