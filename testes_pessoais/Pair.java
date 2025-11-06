public class Pair <A,B> {
    private A first;
    private B second; 
    Pair(A a, B b){
        first = a;
        second = b;
    }
    public A getfirst(){
        return first;
    }
    public B getsecond(){
        return second;
    }
}
