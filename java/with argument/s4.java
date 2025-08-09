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
class s4
{
public static void main(String[] args) throws IOException
{

s b1=new s();
System.out.println("Enter three values");
 Scanner b=new Scanner(System.in);
int x=b.nextInt();
int y=b.nextInt();
int a=b.nextInt();
b1.add(x,y,a);
b1.sub(x,y,a);
b1.mul(x,y,a);
b1.div(x,y,a);
}
}