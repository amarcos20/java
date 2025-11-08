import java.util.*;

public class ED089{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int empresas = in.nextInt();
        int flag = in.nextInt();
        int k=0;
        in.nextLine();
            if (flag==0){
                List<Integer> areas = new ArrayList<>();
                while(k < empresas){
                in.nextLong();
                in.nextLine();
                in.nextLine();
                in.nextLine();
                int area = in.nextInt();
                in.nextLong();
                if(!areas.contains(area)){areas.add(area);}
                k++;
            }
            System.out.println(areas.size());
            }
            else if (flag==1){
                Map<Integer,Long> areas = new TreeMap<>();
                while(k < empresas){
                in.nextLong();
                in.nextLine();
                in.nextLine();
                in.nextLine();
                int area = in.nextInt();
                long fatura = in.nextLong();
                if (areas.containsKey(area)){
                    long atual = areas.get(area)+fatura;
                    areas.put(area, atual);
                }
                else{areas.put(area,fatura);}
                k++;
                
            }
            areas.forEach((key,value) -> {System.out.println(key + " " +value);});
            }
          
        in.close();
        }
}
