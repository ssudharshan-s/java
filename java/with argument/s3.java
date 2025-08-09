import java.io.*;
import java.util.*;
class s
{
int z;
public void add(int x,int y,int a)throws IOException
{
z=x+y+a;
System.out.println("Result="+z);
}
public void sub(int x,int y,int a)throws IOException
{
z=x-y-a;
System.out.println("Result="+z);
}
public void mul(int x,int y,int a)throws IOException
{
z=x*y*a;
System.out.println("Result="+z);
}
public void div(int x,int y,int a)throws IOException
{
z=x/y/a;
System.out.println("Result="+z);
}

}
class s3
{
public static void main(String[] args) throws IOException{

s v=new s();
v.add(250,350,150);
v.sub(250,50,30);
v.mul(250,350,5);
v.div(20,5,2);

}
}