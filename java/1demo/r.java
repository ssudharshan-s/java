import java.io.*;
import java.util.*;
class T1
{
int x,y,z;
public void result() throws IOException 
{
System.out.println("Enter two values");
 Scanner t=new Scanner(System.in);
x=t.nextInt();
y=t.nextInt();
z=x+y;
System.out.println("Result: "+z);
}
}
class r
{
public static void main(String[] args) throws IOException
{
T1 v=new T1();
v.result();
}
}