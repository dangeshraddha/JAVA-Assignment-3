class Overloading {
public void add() {
int a = 20;
int b = 30;
int c = a + b;
System.out.println("Addition is: " + c);
}
public int add(int a, int b) {
return a + b;
}
public double add(double a, double b) {
return a + b;
}
public static void main(String args[]) {
Overloading o = new Overloading();
o.add();
int i = o.add(49, 32);
System.out.println("Addition is: " + i);
double j = o.add(54.3, 90.0);
System.out.println("Addition is: " + j);
}
}
