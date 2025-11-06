class Person {
    private String name;
    private int age;
    Person(String n, int a){
        name = n;
        age = a;
    }
    String getName(){
        return name;
    }
    int getAge(){
        return age;
    }
}
class Student extends Person {
    private int number;
    Student(String n, int a, int m) {
        super(n,a);
        number = m;
    }
    int getNumber(){
        return number;
    }
}
class TestStudent {
    public static void main(String[] args) {
        Student a = new Student("Zé", 19, 1234567);
        System.out.println(a.getName());
        System.out.println(a.getAge());
        System.out.println(a.getNumber());

    }
}