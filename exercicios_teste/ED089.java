import java.util.*;

public class ED089 {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n_empresas = in.nextInt();
        int flag = in.nextInt();
        in.nextLine();
        
        if(flag==0){
            Set<Integer> areas = new HashSet<>();
            int i=0;    
            while(i<n_empresas){
                    in.nextLong();
                    in.nextLine();
                    in.nextLine();
                    in.nextLine();
                    int area =in.nextInt();
                    in.nextLine();
                    in.nextLong();
                    
                    if(!areas.contains(area)){areas.add(area);}
                    i++;
            }
            System.out.println(areas.size());
        }
        
        if(flag==1){
            Map<Integer,Long> dici = new TreeMap<>();
            int i=0;
            while(i<n_empresas){
                in.nextLong();
                in.nextLine();
                in.nextLine();
                in.nextLine();
                int area = in.nextInt();
                in.nextLine();
                long capital = in.nextLong();
                
                if(!dici.containsKey(area)){
                    dici.put(area,capital);
                }
                else {
                    long soma = dici.get(area) + capital;
                    dici.put(area,soma);
                }
                i++;
            }
            dici.forEach((key, value) -> {
                System.out.println(key + " " + value);
            });
        }
        in.close();
    }
}