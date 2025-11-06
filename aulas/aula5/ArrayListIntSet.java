public class ArrayListIntSet implements IntSet {
    private int size;
    private int[] elem;
    public ArrayListIntSet(int maxSize){
        elem = new int[maxSize];
        size = 0;
    }
    public int size() {
        return size;
    }
    public void clear(){
        size = 0;
    }
    public boolean contains(int x){
        for (int i=0;i<size;i++) {
            if (elem[i]==x) {
            return true;
        }
    }
    return false;

    }

    public boolean add(int x){
        if (size >= elem.length) {
        throw new IllegalStateException("Limite da lista atingido.");
    }
        if (!contains(x)) {
            elem[size] = x;
            size ++;
            return true;
        }
        return false;
    }

    public boolean remove(int x) {
    if (contains(x)) {
        int pos = 0;
        while (elem[pos] != x) pos++;  // descobrir posição de x
        size--;
        elem[pos] = elem[size];        // trocar último elemento pelo que se removeu
        return true;
    }
    return false;
}
    @Override
    public boolean equals(IntSet s) {
    if (!(s instanceof ArrayListIntSet)) return false;
    ArrayListIntSet other = (ArrayListIntSet) s;
    if (this.size != other.size) return false;
    for (int i = 0; i < this.size; i++) {
        if (!other.contains(this.elem[i])) return false;
    }
    return true;
}

    public IntSet intersection(IntSet s){
    ArrayListIntSet output = new ArrayListIntSet(this.elem.length);   
        for (int i=0;i<this.size;i++){
            if (s.contains(this.elem[i])){
                output.add(this.elem[i]);
                }
        }
        return output;
    }

    @Override
    public String toString(){
        String out = "{";
        for (int i = 0; i < size; i++) {
            if (i>0) {out += "," ;}
            out += elem[i];
            }
    out += "}";
    return out;
    }
}
