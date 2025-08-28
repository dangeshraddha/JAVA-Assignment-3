class Employee {
int salary=25000;
void show(){
System.out.println("Employee Class");
}
}
class Programmer extends Employee{
int bonus=10000;
void display(){
System.out.println("Programmer Class");
}
}
class Tester extends Employee{
int bonus=5000;
void Dis(){
System.out.println("Tester class");
}
}


class Main{
public static void main(String args[]){
Programmer p=new Programmer();
int pSal=p.salary+p.bonus;
p.show();
p.display();
System.out.println("Salary of Programmer:"+pSal+"\n\n");
Tester t=new Tester();
int tSal=t.salary+t.bonus;
t.show();
t.Dis();
System.out.println("Salary of Tester:"+tSal);

}
}
