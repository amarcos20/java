import java.util.*;
public class ED195{
    public static boolean balanced(String s){
        LinkedListStack<Character> list = new LinkedListStack<>();
        char[] array = s.toCharArray();
        for (char c : array){

            if(c==('(') || c=='[' || c=='{')
                list.push(c);

            else if(c==(')') || c==']' || c=='}'){
                if(list.isEmpty()){return false;}

            if(c==(')')){
                if (list.pop()!=('(')){return false;}
            }
            else if(c==(']')){
                if (list.pop()!=('[')){return false;}
            }
            else {
                if (list.pop()!=('{')){return false;}
            }
            

            }
            }
        
        
    return list.isEmpty();
}
}

