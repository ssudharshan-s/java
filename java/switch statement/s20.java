import java.io.*;
import java.util.*;
class s
{
int n,x,y;
public void display()throws IOException
{
System.out.println("Enter a two  number:");
Scanner t=new Scanner(System.in);
x=t.nextInt();
y=t.nextInt();
System.out.println("Enter your choice");
n=t.nextInt();
switch(n)
{
case 1:
{
n=x+y;
System.out.println("addition:"+n);
break;
}
case 2:
{
n=x-y;
System.out.println("subtract:"+n);
break;
}
case 3:
{
n=x*y;
System.out.println("multiple:"+n);
break;
}
case 4:
{
n=x/y;
System.out.println("div:"+n);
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
class s20
{
public static void main(String []args)throws IOException
{
s v=new s();
v.display();
}
}