import java.io.*;
import java.util.*;
class demo2
{
public static void main(String[] args)throws IOException
{
int x,y,z;
System.out.println("Enter two values");
Scanner t=new Scanner(System.in);
x=t.nextInt();
y=t.nextInt();
z=x+y;
System.out.println("Result :"+z);
}
}