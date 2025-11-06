import java.util.*;

public class Hexagono {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Digite o tamanho do lado do hexágono (ex: 3, 4, ...): ");
        int side = in.nextInt(); // O lado do hexágono (altura do triângulo superior)
        
        // A largura total será baseada no triângulo superior.
        // Se a altura do triângulo é 'side', a largura da base é (2*side - 1) 
        // ou (2*side) se considerarmos a matriz com 'side' como o 'middle' do seu código original.
        // Vamos manter a lógica de que a largura total (width) é 2*side (para ter 'side' de altura)
        int width = 2 * side; // A largura máxima da matriz (e do retângulo)
        int height = 2 * side; // A altura do hexágono é aproximadamente 2*side.

        // Para simplificar a lógica de espaços (como no seu código)
        // a altura do triângulo é 'side', a largura do retângulo é 'width', a altura do retângulo é 'side'.
        // Altura total: side (triângulo cima) + side (retângulo) + side (triângulo baixo) = 3 * side.
        
        // Para uma forma de hexágono mais "achatada", vamos usar:
        // Altura do triângulo superior: side (ex: 3)
        // Altura do corpo retangular: side - 1 ou side (ex: 2 ou 3)
        // Altura do triângulo inferior: side (ex: 3)
        
        // Vamos usar side para a altura do triângulo, side-1 para o retângulo, e side para o triângulo inferior.
        // Isso resulta num hexágono mais proporcional com um lado 'side'.
        if (side < 2) {
            System.out.println("O tamanho deve ser 2 ou maior.");
            return;
        }
        
        int rect_height = side - 1; // Altura da secção retangular
        int total_height = side + rect_height + side;
        
        char[][] m = new char[total_height][width];
        
        // 1. Inicializa a Matriz com espaços
        for (int i = 0; i < total_height; i++) {
            Arrays.fill(m[i], ' ');
        }
        
        // 2. Constrói o Triângulo Superior (Linhas 0 a side-1)
        for (int i = 0; i < side; i++) {
            int num_spaces = side - 1 - i; // Espaços de cada lado (diminui a cada linha)
            int start = num_spaces;
            int end = width - num_spaces;
            for (int j = start; j < end; j++) {
                m[i][j] = '*';
            }
        }
        
        // 3. Constrói a Secção Retangular (Linhas side a side + rect_height - 1)
        int rect_start_row = side;
        int rect_end_row = rect_start_row + rect_height;
        // O retângulo tem a largura máxima (width)
        for (int i = rect_start_row; i < rect_end_row; i++) {
            for (int j = 0; j < width; j++) {
                m[i][j] = '*';
            }
        }
        
        // 4. Constrói o Triângulo Inferior (Linhas rect_end_row a total_height - 1)
        // Ele inverte a lógica do triângulo superior, aumentando os espaços.
        for (int i = 0; i < side; i++) { // i percorre de 0 a side-1
            int current_row = rect_end_row + i;
            int num_spaces = i; // Espaços de cada lado (aumenta a cada linha)
            int start = num_spaces;
            int end = width - num_spaces;
            for (int j = start; j < end; j++) {
                m[current_row][j] = '*';
            }
        }
        
        // 5. Imprime o Hexágono
        System.out.println("\n--- Seu Hexágono (Tamanho do lado: " + side + ") ---\n");
        for (int i = 0; i < total_height; i++) {
            for (int j = 0; j < width; j++) {
                System.out.print(m[i][j]);
            }
            System.out.println();
        }
        System.out.println("\n----------------------------------------------\n");
    }
}
