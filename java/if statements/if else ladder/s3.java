import java.io.*;
import java.util.*;
class s
{
public void display(int n)throws IOException
{
if(n==2000)
{
System.out.println("shan");
}
else if(n==2002)
{
System.out.println("sudhar");
}
else if(n==2003)
{
System.out.println("sudharshan");
}
else 
{
System.out.println("invalid");
}
}
}
class s3
{
public static void main(String []args)throws IOException
{
s v=new s();
System.out.println("Enter your register number");
Scanner t=new Scanner(System.in);
int n=t.nextInt();
v.display(n);
}
}