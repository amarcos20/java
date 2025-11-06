class TestRectangle {
   public static void main(String[] args) {
      Point a = new Point(1,1);
      Point b = new Point(2,2);
      Point c = new Point(3,4);
      Point d = new Point(8,2);

      // Definição das variáveis Rectangle (v1, v2, v3, v4, v5 no seu input)
      // Linhas: 1 rectangle2 1 3 (rect de v1 e v3), 2 rectangle4 2 3 9 6, etc.
      Rectangle amarelo  = new Rectangle(a, c);          // v1 (Rectangle)
      Rectangle laranja  = new Rectangle(2, 3, 9, 6);    // v2 (Rectangle)
      Rectangle verde    = new Rectangle(3, 4, 4, 5);    // v3 (Rectangle)
      Rectangle azul     = new Rectangle(5, 1, 6, 5);    // v4 (Rectangle)
      Rectangle vermelho = new Rectangle(7, 3, 9, 5);    // v5 (Rectangle)

      // ----------------------------------------------------
      // EXECUÇÃO DOS MÉTODOS (Baseado no seu input)
      // O formato é: [Variavel] [Método] [Argumento opcional]
      // ----------------------------------------------------

      // 1 perimeter (v1.perimeter())
      System.out.println("Perimetro do retangulo amarelo (v1) = " + amarelo.perimeter()); // Esperado: 10
      
      // 2 perimeter (v2.perimeter())
      System.out.println("Perimetro do retangulo laranja (v2) = " + laranja.perimeter()); // Esperado: 20
      
      // 1 area (v1.area())
      System.out.println("Area do retangulo amarelo (v1) = " + amarelo.area());           // Esperado: 6
      
      // 2 area (v2.area())
      System.out.println("Area do retangulo laranja (v2) = " + laranja.area());           // Esperado: 21                   
      
      // 1 pointInside 2 (v1.pointInside(v2)) -> amarelo.pointInside(b)
      System.out.println("Ponto B (v2) dentro rectangulo amarelo (v1)? " + amarelo.pointInside(b)); // Esperado: true
      
      // 1 pointInside 4 (v1.pointInside(v4)) -> amarelo.pointInside(d)
      System.out.println("Ponto D (v4) dentro rectangulo amarelo (v1)? " + amarelo.pointInside(d)); // Esperado: false
      
      // 2 rectangleInside 3 (v2.rectangleInside(v3)) -> laranja.rectangleInside(verde)
      System.out.println("Retangulo verde (v3) dentro do laranja (v2)? " + laranja.rectangleInside(verde));       // Esperado: true
      
      // 2 rectangleInside 4 (v2.rectangleInside(v4)) -> laranja.rectangleInside(azul)
      System.out.println("Retangulo azul (v4) dentro do laranja (v2)? " + laranja.rectangleInside(azul));         // Esperado: false
      
      // 2 rectangleInside 5 pa (v2.rectangleInside(v5)) -> laranja.rectangleInside(vermelho)
      System.out.println("Retangulo vermelho (v5) dentro do laranja (v2)? " + laranja.rectangleInside(vermelho)); // Esperado: true
   }
}