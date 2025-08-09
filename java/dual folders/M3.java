import java.io.*;


import shan.A3;

class M2 extends A3

{

int z;

public void display()

{

z=x+y;

System.out.println("Result: "+z);

}

}

class M3

{

public static void main(String[] args) throws IOException

{

M2 v=new M2();

v.setdata();
v.display();
}
}