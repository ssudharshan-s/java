import java.io.*;
import java.util.*;
class s
{
int n,q,a;
public void display()throws IOException 
{
System.out.println("Enter the mobile code");
Scanner t=new Scanner(System.in);
n=t.nextInt();

if(n==1)
{
System.out.println("name:oppo");
System.out.println("Enter the quantity ");
q=t.nextInt();
a=q*20000;
System.out.println("amount:"+a);
}
else if(n==2)
{
System.out.println("name:vivo");
System.out.println("Enter the quantity ");
q=t.nextInt();
a=q*25000;
System.out.println("amount:"+a);
}
else if(n==3)
{
System.out.println("name:samsung");
System.out.println("Enter the quantity ");
q=t.nextInt();
a=q*21000;
System.out.println("amount:"+a);
}
else
{
System.out.println("invalid");
}
}
}
class s4
{
public static void main(String []args) throws IOException
{
s v=new s();
v.display();
}
} 
 