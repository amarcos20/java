import java.util.Scanner;
public class ED005 {
    
    // Método auxiliar para avaliar uma única expressão RPN
    private static String avaliarRPN(String expressao) {
        // Usamos a sua LinkedListStack, parametrizada para Integers
        LinkedListStack<Integer> stack = new LinkedListStack<>();
        
        // Divide a string em tokens, ignorando espaços múltiplos
        String[] tokens = expressao.split("\\s+");
        
        // Se a expressão está vazia após a divisão, é incorreta
        if (tokens.length == 0 || (tokens.length == 1 && tokens[0].isEmpty())) {
            return "Expressao Incorrecta";
        }

        for (String token : tokens) {
            
            // 1. Tenta tratar o token como um número inteiro (operando)
            try {
                int numero = Integer.parseInt(token);
                stack.push(numero);
            } 
            // 2. Se não for um número (NumberFormatException), trata como operador
            catch (NumberFormatException e) {
                
                // --- Verificação de Erro 1: Operandos Insuficientes ---
                if (stack.size() < 2) {
                    return "Expressao Incorrecta"; // Pilha deve ter pelo menos 2 elementos
                }

                int op2 = stack.pop(); // Primeiro a sair: SEGUNDO operando
                int op1 = stack.pop(); // Segundo a sair: PRIMEIRO operando
                int resultado = 0;

                // --- Verificação de Operador e Cálculo (Correção da Ordem e da Comparação) ---
                // ***USAR .equals() PARA COMPARAÇÃO DE STRINGS***
                if (token.equals("+")) {
                    resultado = op1 + op2;
                } else if (token.equals("-")) {
                    resultado = op1 - op2; // Correto: op1 - op2
                } else if (token.equals("*")) {
                    resultado = op1 * op2;
                } else if (token.equals("/")) {
                    resultado = op1 / op2; // Correto: op1 / op2
                } else {
                    // Token desconhecido que não é número nem operador válido
                    return "Expressao Incorrecta"; 
                }

                // Insere o resultado da operação de volta na pilha
                stack.push(resultado);
            }
        }
        
        // --- Verificação de Erro 2: Validação Final ---
        // No final, a pilha DEVE ter exatamente 1 elemento (o resultado final)
        if (stack.size() == 1) {
            return String.valueOf(stack.pop());
        } else {
            return "Expressao Incorrecta"; // Sobraram números ou a pilha está vazia
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        // Leitura do número de expressões (N)
        int N = in.nextInt();
        in.nextLine(); // Consumir o newline após nextInt()
        
        // Loop principal para processar as N expressões
        for (int i = 0; i < N; i++) {
            String expressao = in.nextLine();
            String resultado = avaliarRPN(expressao);
            System.out.println(resultado);
        }
    }
}