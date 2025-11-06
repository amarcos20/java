public class TestGalo {
    public static void main(String[] args) {
        JogoGalo jogo = new JogoGalo(); // construtor vazio ou adaptado
        jogo.carregarTabuleiroDeFicheiro("tabuleiro.txt");
        jogo.mostrarTabuleiro();

        if (jogo.vitoria('X')) {
            System.out.println("Jogador X venceu!");
        } else if (jogo.vitoria('O')) {
            System.out.println("Jogador O venceu!");
        } else {
            System.out.println("Empate ou jogo inválido.");
        }
    }
}

