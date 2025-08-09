import java.io.*;
import java.util.*;
class s1
{
int x,y;
public void settle()
{
x=100;
y=200;
}
}
class s2 extends s1
{
int z;
public void display()
{
z=x+y;
System.out.println(z);
}
}
class s25
{
public static void main(String []args)throws IOException
{
s2 v=new s2();
v.settle();
v.display();
}
}