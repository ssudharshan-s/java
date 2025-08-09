import java.io.*;
import java.util.*;
class s1
{
int x;
public void settle()
{
x=100;
}
}
class s2 extends s1
{
int y;
public void display()
{
y=x+100;
}
}
class s3 extends s2
{
int z;
public void data()
{
z=y+100;
System.out.println(z);
}
}
class s27
{
public static void main(String []args)throws IOException
{
s3 v=new s3();
v.settle();
v.display();
v.data();
}
}