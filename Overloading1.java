class Overloading1
{
public int add(int a , int b)
{
return a + b ;
}
public int add(int a , int b , int c)
{
return a + b + c;
}
public static void main(String args[])
{
Overloading1 o = new  Overloading1();
System.out.println("Addition is " + o.add( 2 , 3));
System.out.println("Addition is " +o.add( 3, 4, 5));
}
}


