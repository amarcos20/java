import java.util.*;
class Cliente{
    String nome;
    int televisoes;
    Cliente(String a, int b){
        nome = a;
        televisoes = b;
    }
    @Override
    public String toString(){
        return nome + " " + televisoes;
    }
}
class Televisoes{
    int dia;
    int tvs_vendidas_dia;
    int total_vs=0;
    Televisoes(int a, int b, int c){
        dia = a;
        tvs_vendidas_dia += b;
        total_vs+=c;
    }
}
public class ED282{
    public static void main(String[] args){    
    Scanner in = new Scanner(System.in);
    int T = in.nextInt();
    in.nextLine();
    int N = in.nextInt();
    in.nextLine();
    int k=0;
    LinkedListQueue<Cliente> clientes = new LinkedListQueue<>();
    while(k<n_clientes){
        String nome = in.next();
        int n_tvs = in.nextInt(); 
        Cliente cliente = new Cliente(nome,n_tvs);
        clientes_nao_atendidos.enqueue(cliente);
        k++;
        }        



    int dia = 1;    
    int tvsTotal = 0;

    while(!clientes.isEmpty()){
        Cliente clienteInicioDia = fila.first(); 
        int tvsDia = 0;
        while (true) {
        Cliente clienteAtual = fila.dequeue();
        int aVender = Math.min(T, clienteAtual.televisoes);
        clienteAtual.televisoes -= aVender;
        tvsDia += aVender;
        tvsTotal += aVender;
        if (clienteAtual.televisoes == 0) {
                    System.out.println(clienteAtual.nome + " " + dia + " " + tvsDia + " " + tvsTotal);
        }
        }
        for(int i=0;i<clientes_atendidos.length;i++){
            Cliente out = clientes_atendidos.dequeue();
            System.out.println(out.nome + " " + Televisoes.dias + " " + Televisoes.tvs_vendidas_dia + " " +Televisoes.total_vs );
        }
    }
}
}
