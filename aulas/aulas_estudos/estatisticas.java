import java.util.*;
public class estatisticas{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        double sum=0;
        int[] array = new int[num];
        for (int i=0;i<num;i++){
            array[i] = in.nextInt();
        }
        in.close();
        for (int i=0;i<num;i++){
            sum += array[i];
        }
        Arrays.sort(array);
        int amp = array[num-1]-array[0];
        double mean = sum / num;
        System.out.printf("%.2f", mean );
        System.out.println();
        System.out.print(amp +"\n");
        // System.out.print(Arrays.toString(array)+"\n");
    }
}