class P {
    int age, id;
    String name;
    void naming(String name) {
        System.out.println("Name: "+ name);
    }
}
class child extends P {
    void ageN(int age) {
        System.out.println("Age of Student is:"+ age);
    }
}
public class Studentls8 {
    public static void main(String[] args) {
        Child s = new Child();
        s.naming("Aashish");
        s.ageN(14);
    }
}
