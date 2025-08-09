import java.io.*;
import java.util.*;
class s 
{
int m;
public void display() throws IOException
{
System.out.println("Enter your mark in +2");
Scanner t=new Scanner(System.in);
m=t.nextInt();
if(m>=500)
{
System.out.println("congratulation");
}
System.out.println("thank you");
}
}
class r1
{
public static void main(String[] args) throws IOException
{
s v=new s();
v.display();
}
}

