import java.io.*;
import java.util.*;
class s
{
public void display(int x, int y)
{
if(x>y)
{
System.out.println(x+"is biggest");
}
else
{
System.out.println(y+"is biggest");
}
}
}
class r4
{
public static void main(String[] args) throws IOException
{
s v=new s();
System.out.println("Enter two values");
Scanner t=new Scanner(System.in);
int x=t.nextInt();
int y=t.nextInt();
v.display(x,y);

}
}