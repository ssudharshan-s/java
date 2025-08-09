import java.io.*;
import java.util.*;
class s 
{
int arrear,percentage;
public void display()throws IOException
{
System.out.println("Enter your arrear and percentage");
Scanner t=new Scanner(System.in);
arrear=t.nextInt();
percentage=t.nextInt();
if(arrear <=2)
{
if(percentage >=75)
{
System.out.println("your selected");
}
else 
{
System.out.println("not eligible");
}
}
else
{
System.out.println("not eligible");
}
}
}

class s13
{
public static void main(String[] args) throws IOException
{
s v=new s();
v.display();
}
}
