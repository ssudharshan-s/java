import java.io.*;
import java.util.*;
class s
{
int n;
public void display()throws IOException
{
System.out.println("Enter a number");
Scanner t=new Scanner(System.in);
n=t.nextInt();
switch(n)
{
case 1:
{
System.out.println("One");
break;
}
case 2:
{
System.out.println("two");
break;
}
case 3:
{
System.out.println("three");
break;
}
default:
{
System.out.println("invalid");
break;
}
}
}
}
class s19
{
public static void main(String []args)throws IOException
{
s v=new s();
v.display();
}
}