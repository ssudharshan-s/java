import java.io.*;
import java.util.*;
class s
{
int a,b,c,d,e,f,g;
public void add() throws IOException 
{
System.out.println("Enter five values");
 Scanner b1=new Scanner(System.in);
a=b1.nextInt();
b=b1.nextInt();
c=b1.nextInt();
d=b1.nextInt();
e=b1.nextInt();
f=a+b+c+d+e;
g=f/5;
System.out.println("Enter five numbers:"+f);
System.out.println("Enter five numbers avg:"+g);
}
}
class s1
{
public static void main(String[] args) throws IOException
{
s k=new s();
k.add();
}
}