import java.io.*;
import java.util.*;
class s1
{
double r;
public void setdata()
{
Scanner t=new Scanner(System.in);
System.out.println("Enter r");
r=t.nextDouble();
}
}
class s2 extends s1
{
double a;
public void square()
{
a=3.14*r*r;
System.out.println(a);
}
}
class s3 extends s1
{
double p;
public void data()
{
p=2*3.14*r;
System.out.println(p);
}
}
class s33
{
public static void main(String []args)throws IOException
{
s2 v1=new s2();
v1.setdata();
v1.square();
s3 v2=new s3();
v2.setdata();
v2.data();
}
}