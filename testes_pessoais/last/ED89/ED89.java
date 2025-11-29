import java.util.*;
public class ED89{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int flag = in.nextInt();
        in.nextLine();
        if(flag==0){
        Set<Integer> areas = new HashSet<>();
        int k=0;
        while(k<n){
            in.nextLong();
            in.nextLine();
            in.nextLine();
            in.nextLine();
            int area = in.nextInt();
            in.nextLine();
            in.nextLong();
            areas.add(area);
            k++;
            }
            System.out.println(areas.size());
            }
        else if(flag==1){
            Map<Integer,Long> map = new TreeMap<>();
            int i=0;
            while(i<n){
            in.nextLong();
            in.nextLine();
            in.nextLine();
            in.nextLine();
            int area = in.nextInt();
            in.nextLine();
            long faturacao = in.nextLong();
            i++;
        if(!map.containsKey(area)){
            map.put(area,faturacao);
            }
        else{
            long atual = map.get(area);
            long new_ = atual + faturacao;
            map.put(area,new_);
            }
        }
        
            map.forEach((key,value)->{
                System.out.println(key+" "+value);
        });
    }
}
}
