public interface Intset{
    public boolean contains(int x);
    public boolean add(int x);
    public boolean remove(int x);
    public int size();
    public void clear();




}