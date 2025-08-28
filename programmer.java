class Employee
{
int salary=25000;
void show()
{
System.out.println("Employee class");
}
}
public class Programmer extends Employee
{
int bouns=10000;
void display()
{
System.out.println("Programmer class");
}
public static void main(String args[])
{
Programmer p=new Programmer();
int total = p.salary + p.bouns;
p.show();
p.display();
System.out.println("Salary of programmer is : "+total);
}
}
