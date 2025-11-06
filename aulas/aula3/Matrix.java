import java.util.Scanner;

class Matrix {
   int data[][]; // os elementos da matriz em si
   int rows;     // numero de linhas
   int cols;     // numero de colunas

   // construtor padrao de matriz
   Matrix(int r, int c) {
      data = new int[r][c];
      rows = r;
      cols = c;
   }

   // Ler os rows x cols elementos da matriz
   public void read(Scanner in) {
      for (int i=0; i<rows; i++)
         for (int j=0; j<cols; j++)
            data[i][j] = in.nextInt();
   }

   // Representacao em String da matrix
   public String toString() {
      String ans = "";
      for (int i=0; i<rows; i++) {
         for (int j=0; j<cols; j++)
            ans += data[i][j] + " ";
         ans += "\n";
      }
      return ans;
   }
   public static Matrix identity(int n){
      Matrix id = new Matrix(n,n);
      for (int i = 0; i <n;i++){
         id.data[i][i] = 1;
      }
      return id;
      
   }
   public Matrix transpose(){
      Matrix transpose = new Matrix(this.cols, this.rows);
      for (int i=0;i<this.rows;i++) {
         for (int j=0;j<this.cols;j++) {
            transpose.data[j][i] = this.data[i][j];
         }
      }
      return transpose;
   }

   public Matrix sum(Matrix m) {
    if (m.rows != this.rows) {
        throw new IllegalArgumentException("Número de linhas diferente");
    }
    if (m.cols != this.cols) {
        throw new IllegalArgumentException("Número de colunas diferente");
    }
    Matrix sum = new Matrix(this.rows, this.cols);
    for (int i = 0; i < this.rows; i++) {
        for (int j = 0; j < this.cols; j++) {
            sum.data[i][j] = this.data[i][j] + m.data[i][j];
        }
    }
    return sum;
   }

   public Matrix multiply(Matrix m) {
      if (this.cols != m.rows) {
         throw new IllegalArgumentException("Número de colunas da primeira matriz deve ser igual ao número de linhas da segunda matriz");
      }
      Matrix result = new Matrix(this.rows, m.cols);
      for (int i = 0; i < this.rows; i++) {
         for (int j = 0; j < m.cols; j++) {
               int sum = 0;
               for (int k = 0; k < this.cols; k++) {
                  sum += this.data[i][k] * m.data[k][j];
               }
               result.data[i][j] = sum;
         }
      }
      return result;
   }
   
}
