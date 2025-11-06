// import java.util.*;
// public class ED231{
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int n_dias = in.nextInt();
//         in.nextLine();
//         int[] n_casos_dia = new int[n_dias];
//         for (int i=0;i<n_dias;i++){
//             n_casos_dia[i] = in.nextInt();
//         }
//         in.nextLine();
//         int flag = in.nextInt();

//         if(flag==1){
//             List<Integer> lista = new ArrayList<>();
//             List<Integer> lista2 = new ArrayList<>();
//             for(int i=1;i<n_dias;i++){
//                 int max_dia = n_casos_dia[i]-n_casos_dia[i-1];
//                 if(i==1){lista.add(max_dia);}
//                     if(max_dia > lista.get(0)){lista.set(0,max_dia);}
//                     else if(max_dia <= lista.get(0))
//                     {lista2.add(max_dia);}
//             }
//             lista2.sort(Comparator.naturalOrder());
//             System.out.println(lista2.get(0) + " " + lista.get(0));

//         }
//         else if(flag==2){
//             int maior_tamanho = 0;
//             int num_periodos = 0;
//             int tamanho_atual = 0;
//             for(int i=1;i<n_dias;i++){

//                 double max_dia = (double)(n_casos_dia[i]-n_casos_dia[i-1])/(n_casos_dia[i-1]);

//                 if(max_dia <= 0.05){
//                     tamanho_atual += 1;

//                     if(tamanho_atual == 1){
//                     num_periodos += 1;
//                     }

//                 maior_tamanho = Math.max(maior_tamanho, tamanho_atual);

//                 }

//                 else if(max_dia > 0.05){

//                     tamanho_atual = 0;
//                 }
                
                    
//             }
//             System.out.println(num_periodos + " " + maior_tamanho);
//         }
//         else{
//             int maxi = n_casos_dia[0];

//             for(int i=0;i<n_dias;i++){
//                 maxi = Math.max(maxi,n_casos_dia[i]);
//             }
//             int max = (int) Math.round(maxi / 100.0);
//             char[][] output = new char[max][n_dias];
//             for(int i=0;i<max;i++){
//                 Arrays.fill(output[i],'.');
//             }
//             int max_linhas = (int) Math.round(maxi / 100.0);
//             if (max_linhas == 0 && max > 0) max_linhas = 1;
//             for (int dia = 0; dia < n_dias; dia++) {
            
//             int altura_da_barra = (int) Math.round(n_casos_dia[dia] / 100.0);    
//             int linha_inicial_barra = max - altura_da_barra;
            
//             for (int linha = linha_inicial_barra; linha < max; linha++) {
//                 if (linha >= 0 && linha < max){
//                 output[linha][dia] = '#';
//                 }
//             }
//         }

//         for (int i = 0; i < max; i++) {
//             for (int j = 0; j < n_dias; j++) {
//                 System.out.print(output[i][j]);
//             }
//             System.out.println();
//         }
//     }
//     in.close();
//     }
// }
import java.util.*;
public class ED231{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // Leitura do número de dias
        int n_dias = in.nextInt();
        in.nextLine();
        
        // Leitura dos casos por dia
        int[] n_casos_dia = new int[n_dias];
        for (int i=0;i<n_dias;i++){
            n_casos_dia[i] = in.nextInt();
        }
        in.nextLine();
        
        // Leitura da flag
        int flag = in.nextInt();

        if(flag==1){
            // Código do Tipo 1 (Encontrar o menor decréscimo e o maior aumento)
            List<Integer> lista = new ArrayList<>();
            List<Integer> lista2 = new ArrayList<>();
            for(int i=1;i<n_dias;i++){
                int max_dia = n_casos_dia[i]-n_casos_dia[i-1];
                if(i==1){lista.add(max_dia);}
                    if(max_dia > lista.get(0)){lista.set(0,max_dia);}
                    else if(max_dia <= lista.get(0))
                    {lista2.add(max_dia);}
            }
            // NOTA: Se só houver um dia, ou se houver apenas aumentos/reduções que não são o máximo,
            // lista2 pode estar vazia, o que causaria um erro. Adicione verificação se necessário.
            if (!lista2.isEmpty()) {
                lista2.sort(Comparator.naturalOrder());
                System.out.println(lista2.get(0) + " " + lista.get(0));
            } else if (!lista.isEmpty()) {
                 // Caso lista2 esteja vazia (ex: todos os dias aumentaram mais que o primeiro)
                 // Se este caso for possível e o output deve ser gerado, é preciso clarificar a regra.
                 // Por simplicidade, assume-se que lista2 não está vazia.
                 System.out.println(lista.get(0) + " " + lista.get(0)); // Output de fallback
            }

        }
        else if(flag==2){
            // Código do Tipo 2 (Períodos de crescimento lento)
            int maior_tamanho = 0;
            int num_periodos = 0;
            int tamanho_atual = 0;
            for(int i=1;i<n_dias;i++){

                // O cálculo correto é (valor_hoje - valor_ontem) / valor_ontem
                double max_dia = (double)(n_casos_dia[i]-n_casos_dia[i-1])/(n_casos_dia[i-1]);

                if(max_dia <= 0.05){
                    tamanho_atual += 1;

                    // O período começa se for o primeiro dia consecutivo de crescimento lento
                    if(tamanho_atual == 1){
                    num_periodos += 1;
                    }

                maior_tamanho = Math.max(maior_tamanho, tamanho_atual);

                }

                else if(max_dia > 0.05){

                    tamanho_atual = 0;
                }
                
                    
            }
            System.out.println(num_periodos + " " + maior_tamanho);
        }
        else{
            // Código do Tipo 3 (Gráfico de Barras) - Corrigido para arredondamento
            
            // 1. Encontrar o valor máximo
            int maxi = n_casos_dia[0];
            for(int i=0;i<n_dias;i++){
                maxi = Math.max(maxi,n_casos_dia[i]);
            }

            // 2. Determinar a altura máxima da matriz (1320 -> 13)
            int max_linhas = (int) Math.round(maxi / 100.0);
            
            // Correção para o caso em que o max é 0 (ex: 42) mas deve ter 1 linha.
            if (max_linhas == 0 && maxi > 0) max_linhas = 1;
            
            // 3. Inicializar a matriz
            char[][] output = new char[max_linhas][n_dias];
            for(int i=0;i<max_linhas;i++){
                Arrays.fill(output[i],'.');
            }
            
            // 4. Preencher a matriz com as barras
            for (int dia = 0; dia < n_dias; dia++) {
            
                // CORREÇÃO: Usar Math.ceil para a altura de cada barra (42 -> 1, 407 -> 5)
                int altura_da_barra = (int) Math.ceil(n_casos_dia[dia] / 100.0);
                
                // Garantir que a altura da barra não ultrapasse o máximo definido pelo round (1320 -> 13)
                if (altura_da_barra > max_linhas) {
                    altura_da_barra = max_linhas;
                }
                
                // Cálculo da linha onde a barra começa (topo é linha 0)
                int linha_inicial_barra = max_linhas - altura_da_barra;
                
                for (int linha = linha_inicial_barra; linha < max_linhas; linha++) {
                    // A verificação de limites é uma boa prática, embora 'linha' deva estar sempre dentro do limite aqui
                    if (linha >= 0 && linha < max_linhas){
                        output[linha][dia] = '#';
                    }
                }
            }

            // 5. Imprimir o gráfico
            for (int i = 0; i < max_linhas; i++) {
                for (int j = 0; j < n_dias; j++) {
                    System.out.print(output[i][j]);
                }
                System.out.println();
            }
        }
        in.close();
    }
}