import java.util.Scanner;

class Student {
int a, b, c;
int sum_n;
double avg_n;
void display() {
Scanner sc = new Scanner(System.in);
System.out.println("enter the math marks");
a = sc.nextInt();
System.out.println("enter the physics marks");
b = sc.nextInt();
System.out.println("enter the python marks");
c = sc.nextInt();
}
void sum() {
sum_n = a + b + c;
System.out.println("sum is :" + sum_n);
}
void avg() {
avg_n = sum_n / 3.0;
System.out.println("average is:" + avg_n);
 }
}

public class Sem_2 extends Student {
public static void main(String[] args) {
Sem_2  s = new Sem_2();
s.display();
s.sum();
s.avg();
 }
}
