import java.io.*;
import java.util.*;
class s
{
int z;
public void display(int x,int y)throws IOException
{
z=x+y;
System.out.println("Result="+z);
}
}
class s2
{
public static void main(String[] args) throws IOException
{
s v=new s();
v.display(250,350);
}
}