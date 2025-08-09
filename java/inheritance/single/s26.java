import java.io.*;
import java.util.*;
class s1
{
int n;
public void settledata()
{
System.out.println("Enter a number");
Scanner t=new Scanner(System.in);
n=t.nextInt();
}
}
class s2 extends s1
{
int i,f;
public void display()
{
f=1;
for(i=1; i<=n; i++)
{
f=f*i;
}
System.out.println("Result:"+f);
}
}
class s26
{
public static void main(String []args)throws IOException
{
s2 v=new s2();
v.settledata();
v.display();
}
}