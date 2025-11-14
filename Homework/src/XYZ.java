
package notesprogram;

class Parent
{
    Parent()
    {
        System.out.println("Parent constructor called");
    }
}

class Child extends Parent
{
    Child()
    {
        super(); // calls Parent's constructor
        System.out.println("Child constructor called");
    }
}

public class SuperDemo
{
    public static void main(String[] args)
    {
        Child c = new Child();
    }
}