import java.io.*;
import java.util.*;
class s1
{
int x;
public void setdata()
{
x=2;
}
}
class s2 extends s1
{
int y;
public void square()
{
y=x*x;
System.out.println(y);
}
}
class s3 extends s1
{
int z;
public void data()
{
z=x*x*x;
System.out.println(z);
}
}
class s32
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