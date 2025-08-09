import java.io.*;
import java.util.*;
class T1
{
int x,y,z;
public void result() throws IOException 
{
 System.out.println("Enter two values");
 Scanner k=new Scanner(System.in);
x=k.nextInt();
y=k.nextInt();
z=x+y;
System.out.println("Result: "+z);
}
public void sub() throws IOException 
{
 System.out.println("Enter two values");
 Scanner k=new Scanner(System.in);
x=k.nextInt();
y=k.nextInt();
z=x-y;
System.out.println("Result: "+z);
}
public void multi() throws IOException 
{
System.out.println("Enter two values");
 Scanner k=new Scanner(System.in);
x=k.nextInt();
y=k.nextInt();
z=x*y;
System.out.println("Result: "+z);
}
public void div() throws IOException 
{
System.out.println("Enter two values");
 Scanner k=new Scanner(System.in);
x=k.nextInt();
y=k.nextInt();
z=x/y;
System.out.println("Result: "+z);
}
}

class s
{
public static void main(String[] args) throws IOException
{
T1 k=new T1();
k.result();
k.sub();
k.multi();
k.div();
}
}