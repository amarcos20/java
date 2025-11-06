class BooleanArrayIntSet implements IntSet {
    private boolean[] iselem;
    private int size;
    public BooleanArrayIntSet(int maxSize){
        iselem = new boolean[1000001];
        size = 0;
    }

    public boolean contains(int x) {
        return iselem[x];
}
        
        
    public boolean add(int x){
        if (!contains(x)){
            iselem[x] = true;
            this.size++;
            return true;
        }
    return false;
    }
    
    
    public boolean remove(int x){
        if (contains(x)){
            iselem[x] = false;
            size--;
            return true;
        }
        return false;
    }
    public int size(){
        int count= 0;
        for (int i=0;i < iselem.length; i++){
            if (iselem[i]){
                count ++;
            }
        }
        return count;
    }                


    public void clear(){
        this.size=0;
        for (int i=0;i < iselem.length; i++){
            iselem[i]=false;
        }
    }


    public boolean equals(IntSet s){
        for (int i=0;i<iselem.length;i++){
            if (iselem[i] != s.contains(i)){
                return false;
            }
        }
        return true ;
    }
    
    
    
    
    
    public IntSet intersection(IntSet s){
        BooleanArrayIntSet output = new BooleanArrayIntSet(this.iselem.length);  
        for (int i=0;i<iselem.length;i++){
            if (iselem[i] && s.contains(i)){
                output.add(i);
            }
        }
        return output;
    }
}
   
