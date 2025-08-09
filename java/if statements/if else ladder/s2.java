import java.io.*;
import java.util.*;
class s
{
int n;
public void display()throws IOException 
{
System.out.println("Enter your register number");
Scanner t=new Scanner(System.in);
n=t.nextInt();
if(n==2001)
{
System.out.println("Name: shan");
}
else if(n==2002)
{
System.out.println("Name: sudhar");
}
else if(n==2003)
{
System.out.println("Name: sudharshan");
}
else if(n==2004)
{
System.out.println("Name: dharshan");
}
else if(n==2005)
{
System.out.println("Name: harsha");
}
else
{
System.out.println("Invalid");
}
}
}
class s2
{
public static  void main(String []args)throws IOException 
{
s v=new s();
v.display();
}
}