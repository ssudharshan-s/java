import java.io.*;
import shan.A5;

class M5 extends A5

{

int x,y;

public void display(int x, int y)throws IOException

{

if(x>y)
{
System.out.println(x+"is biggest value");
}
else
{
System.out.println(y+"is biggest value");

}
}
}


class M4

{

public static void main(String[] args)throws IOException

{

M5 v=new M5();
v.setdata();
v.display();
}
}