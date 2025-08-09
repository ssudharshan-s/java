import java.io.*;
import java.util.*;
class s
{
int m1,m2,m3,m4,m5;
public void display()throws IOException
{
System.out.println("Enter themark");
Scanner t=new Scanner(System.in);
System.out.println("Tamil");
m1=t.nextInt();
System.out.println("English");
m2=t.nextInt();
System.out.println("maths");
m3=t.nextInt();
System.out.println("science");
m4=t.nextInt();
System.out.println("social science");
m5=t.nextInt();
if(m1>=35||m2>=35||m3>=35||m4>=35||m5>=35)
{
System.out.println("pass");
}
else
{
System.out.println("fail");
}
}
}
class s29
{
public static void main(String []args)throws IOException
{
s v=new s();
v.display();
}
}