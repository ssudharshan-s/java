import java.io.*;

import shan.A1;

class M1 extends A1

{

int z;

public void display()

{

z=x+y;

System.out.println("Result: "+z);

}

}

class M2

{

public static void main(String[] args) throws IOException

{

M1 v=new M1();

v.setdata();
v.display();
}
}