// demonsrate inheritance and method overloading
public class Parent
{
String surname="Dange";
int balance=50000;
public void display()
{
System.out.println("Surname: "+surname+"  Balance: "+balance);
}
}
public class Child extends Parent
{
public static void main(String[] args)
{
Child c = new Child();
c.display();
}
}