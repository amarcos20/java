class Rectangle{
    private Point p1; 
    private Point p2;

    Rectangle(int x1, int y1, int x2, int y2) {
        this.p1 = new Point(x1,y1);
        this.p2 = new Point(x2,y2);
    }
    Rectangle(Point p1, Point p2) {
        this.p1 = new Point(p1.x, p1.y);
        this.p2 = new Point(p2.x, p2.y);
    }
    public int area(){
        return (p2.x-p1.x) * (p2.y-p1.y);
     
    }
    public int perimeter(){
        return 2 * (p2.x-p1.x) + 2 * (p2.y-p1.y);
    }
    public boolean pointInside(Point p) {
        boolean xinside = (p.x >=p1.x && p.x <=p2.x);
        boolean yinside = (p.y >=p1.y && p.y <=p2.y);  
        return xinside && yinside ;

    }
    public boolean rectangleInside(Rectangle r) {
        boolean r_p_x_inside = (r.p1.x >= this.p1.x);
        boolean l_p_x_inside = (r.p2.x <= this.p2.x);
        boolean d_p_y_inside = (r.p1.y >= this.p1.y);
        boolean up_p_y_inside = (r.p2.y <= this.p2.y);
        return r_p_x_inside && l_p_x_inside && d_p_y_inside && up_p_y_inside ;



    }
}   