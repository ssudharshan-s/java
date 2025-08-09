import java.io.*;
import java.util.*;
class s 
{

public void display(int n)
{
if(n < 18)
{
System.out.println(n+"is an not eligable ");
}
else 
{
System.out.println(n+"is an  eligable");
}
}
}
class s12
{
public static void main(String[] args) throws IOException
{
s v=new s();
System.out.println("Enter your age");
Scanner t=new Scanner(System.in);
int n=t.nextInt();
v.display(n);
}
}