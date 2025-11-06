import java.util.*;
public class Rectangle{
    private int x1,x2,y1,y2;

    Rectangle(int x1,int y1,int x2,int y2){
        Point p1 = new Point(x1,y1);
        Point p2 = new Point(x2,y2); 
        this.x1 = Math.min(x1, x2);
        this.x2 = Math.max(x1, x2);
        this.y1 = Math.min(y1, y2);
        this.y2 = Math.max(y1, y2);
    }

    Rectangle(Point p1, Point p2){
        this.x1 = Math.min(p1.x, p2.x);
        this.x2 = Math.max(p1.x, p2.x);
        this.y1 = Math.min(p1.y, p2.y);
        this.y2 = Math.max(p1.y, p2.y);
    }

    
    public int area(){
        int altura = this.y2-this.y1 ;
        int largura = this.x2-this.x1;
        return altura * largura;
    }
    public int perimeter(){
        int altura = this.y2-this.y1 ;
        int largura = this.x2-this.x1;
        return 2*altura + 2*largura;
    }
    public boolean pointInside(Point p){
        if (this.x1 <= p.x && this.x2 >= p.x && this.y1 <= p.y && this.y2 >= p.y) {return true;}
        return false;
    }
    public boolean rectangleInside(Rectangle r){
        if (this.x1 <= r.x1 && this.x2 >=r.x2 && this.y1 <= r.y1 && this.y2>=r.y2) {return true;}
        return false;
    }
}

