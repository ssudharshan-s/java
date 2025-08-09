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
System.out.println(y);
}
}
class s3 extends s2
{
int z;
public void displaydata()
{
z=y+100;
System.out.println(y);
}
}
class s26
{
public static void main(String []args)throws IOException
{
s2 v=new s2();
v.settle();
v.display();
v.displaydata()
}
}