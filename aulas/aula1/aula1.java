public class aula1 {
    public static void main(String[]args){
        Carro meucarro = new Carro("AUDI Q5");
        Carro meucarro1 = new Carro("AUDI Q3");
        Carro meucarro2 = new Carro("AUDI Q2");
        meucarro.Acelarar();

    }
}

class Carro {
    String modelo;
    public Carro(String modelo) {
        this.modelo=modelo;
    }
    public void Acelarar(){
        System.out.print("Vrummmmm " + this.modelo);
    }
}
        
   