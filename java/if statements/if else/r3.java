import java.io.*;
import java.util.*;
class s
{
int x,y;
public void display() throws IOException
{
System.out.println("Enter two values");
Scanner t=new Scanner(System.in);
x=t.nextInt();
y=t.nextInt();
if (x>y)
{
System.out.println(x+"is biggest");
}else{
System.out.println(y+"is biggest");
}
}
}
class r3
{
public static void main(String[] args) throws IOException
{
s v=new s();
v.display();
}
}

