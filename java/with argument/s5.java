import java.io.*;
import java.util.*;
class s
{
int z;
public int display(int x, int y,int a)
{
z=x+y+a;
return z;
}
}
class s5
{
public static void main(String[] args) throws IOException
{
s v=new s();
int k=v.display(200,300,200);
System.out.println("Result ="+k);
}
}