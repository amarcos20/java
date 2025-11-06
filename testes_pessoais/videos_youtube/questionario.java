import java.util.*;
public class questionario{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int guess;
        int results =0;
        //variaveis
        String[] perguntas = {
            "O que é uma classe em Java?",
            "Qual a diferença entre métodos estáticos e não estáticos?",
            "O que significa herança em programação orientada a objetos?",
            "Como funciona o operador '==' em comparação com '.equals()'?",
            "O que é o método main e por que ele é necessário?"
        };


        String[][] opcoes = {
            {
                "Um tipo de variável",
                "Um modelo para criar objetos",
                "Uma função que retorna valores",
                "Um pacote de bibliotecas"
            },
            {
                "Métodos estáticos só funcionam com números",
                "Métodos não estáticos são mais rápidos",
                "Métodos estáticos pertencem à classe, não à instância",
                "Métodos não estáticos não podem usar variáveis"
            },
            {
                "A capacidade de dividir código em partes",
                "A habilidade de criar interfaces gráficas",
                "A possibilidade de um objeto herdar atributos e métodos de outra classe",
                "A forma de compilar código em tempo real"
            },
            {
                "Ambos comparam conteúdo de strings",
                "`==` compara referências, `.equals()` compara conteúdo",
                "`==` é usado para números, `.equals()` para booleanos",
                "Não há diferença entre eles"
            },
            {
                "É o método que inicia o programa",
                "Serve para imprimir no ecrã",
                "É usado para criar objetos",
                "É obrigatório apenas em classes abstratas"
            }
        };
        int[] respostasCorretas = {1, 2, 2, 1, 0};

        for(int i= 0; i <perguntas.length; i++){
            System.out.println(perguntas[i]);
            System.out.println(); 

                for (String resposta : opcoes[i]){
                    System.out.println(resposta + "");

                }
                System.out.print("Escolha a opção correta: ");
                guess = scanner.nextInt();
                System.out.println(); 
                if(guess == respostasCorretas[i]){
                    System.out.print("CERTO\n");
                    results+=1;}
                else{
                    System.out.print("Errado\n");}
        }
        System.out.printf("O seu resultado foi: %d / %d%n", results, perguntas.length);
        











        scanner.close();

    } 
}