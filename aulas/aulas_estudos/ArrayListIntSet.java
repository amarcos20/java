public class ArrayListIntSet{
    private int size;
    private int[] elem;
    ArrayListIntSet(int maxSize){
        this.size = 0;
        this.elem = new int[maxSize];
    }
    public int size(){
        return size;
    }
    public void clear(){
        size=0;
    }
    public boolean contains(int x){
        for(int i=0; i< maxSize;i++){
            if(elem[i]==x){
                return true;
            }
        }
        return false;
    } 
    public boolean add(int x){
        if (size >= elem.length){
            throw new IllegalStateException("limite")
        }
        if(!contains(x)){
            elem[size]=x;
            size++;
            return true;
        }
        return false;
    }

    public boolean remove(int x){
        if(contains(x)){
            int pos =0;
            while(elem[pos] != x)pos++;
            size--;
            elem[pos]=elem[size];
            return true;
        }
        return false;
    }
    public boolean equals(IntSet s){
        ArrayListIntSet other = new ArrayListIntSet(s);
        if(this.size() != other.size()){return false;}
        for (int i = 0; i < this.size; i++) {
            if (!other.contains(this.elem[i])) return false;
    }
    return true;
    }
    public Intset intersection(Intset s){
        ArrayListIntSet other = new ArrayListIntSet(this.elem.length);
        for (int i=0;i<size;i++){
            if(s.contains(elem[i])){
                other.add(elem[i]);
            }
        }
        return other;
    }
    public String toString(){
        String out = "{";
        for (int i=0;i<size;i++){
            if(i>0){out+=",";}
            out += elem[i];
        }
        out += "}"
        return out;
    }
}
