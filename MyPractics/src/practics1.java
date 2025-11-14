
class practics1 {
    String name;
    int age;

    // Constructor
    practics1(String n, int a) {
        name = n;
        age = a;
        System.out.println("Constructor called!");
    }
}

  public class Main {
    public static void main(String[] args) {
    	practics1 s1 = new practics1("Sneha", 22); // Constructor runs here
        System.out.println(s1.name + " - " + s1.age);
    }
}
