public class Vetor {
    private double x ,y ;
    Vetor(double x0, double y0){
        x = x0;
        y = y0;
    }
    // getters
    public double getX(){
        return x ;
    }
    public double gety(){
        return y;
    }
    // setters
    public void setX(int x1){
        this.x = x1;
    }
    public void setY(int y1){
        this.y = y1;
    }
    @Override
    public String toString(){
        return("(" + (this.x) + "," + (this.y) + ")");
    }

    // public String show(){
    //     return("ola");
    // }



}

class TestVetor{
    public static void main(String[] args){
        Vetor v1 = new Vetor(1,2);
        Vetor v2 = new Vetor(3,4);
        System.out.println(v2);
        }
}