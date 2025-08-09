import java.io.*;
class s22
{
int k;
public s22(int x)
{
k=x;
}
public s22(s22 v)
{
int n=v.k;
System.out.println(n);
}
}
class s23
{
public static void main(String []args)throws IOException
{
s22 a=new s22(500);
s22 b=new s22(a);
}
}