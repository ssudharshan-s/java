import java.io.*;
import java.util.*;
class s 
{

public void display(int n)
{
if(n>0)
{
System.out.println(n+"is an positive number");
}
else 
{
System.out.println(n+"is an negative number");
}
}
}
class s11
{
public static void main(String[] args) throws IOException
{
s v=new s();
System.out.println("Enter a Number");
Scanner t=new Scanner(System.in);
int n=t.nextInt();
v.display(n);
}
}
