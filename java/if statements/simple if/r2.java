import java.io.*;
import java.util.*;
class s 
{

public void display(int m)
{
if(m>=500)
{
System.out.println("congratulation");
}
System.out.println("thank you");

}
}
class r2
{
public static void main(String[] args) throws IOException
{
s v=new s();
System.out.println("Enter your mark in +2");
Scanner t=new Scanner(System.in);
int m=t.nextInt();
v.display(m);
}
}

