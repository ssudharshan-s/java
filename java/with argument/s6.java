import java.io.*;
import java.util.*;
class s
{
int z;
public int add(int x, int y,int a)
{
z=x+y+a;
return z;
}
public int sub(int x, int y,int a)
{
z=x-y-a;
return z;
}
public int mul(int x, int y,int a)
{
z=x*y*a;
return z;
}
public int div(int x, int y,int a)
{
z=x/y/a;
return z;
}

}
class s6
{
public static void main(String[] args) throws IOException
{
s v=new s();
System.out.println("Enter three values");
 Scanner b=new Scanner(System.in);
int x=b.nextInt();
int y=b.nextInt();
int a=b.nextInt();

int k=v.add(x,y,a);
int k2=v.sub(x,y,a);
int k3=v.mul(x,y,a);
int k4=v.div(x,y,a);
System.out.println("Result ="+k);
System.out.println("Result ="+k2);
System.out.println("Result ="+k3);
System.out.println("Result ="+k4);


}
}