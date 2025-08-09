import java.io.*;
import java.util.*;
class M1
{
public static void main(String[] args)throws IOException
{
StringBuilder s1=new StringBuilder("Java");
StringBuilder s2=new StringBuilder("Programming");
StringBuilder s=s1.append(s2);
System.out.println(s.toString());
}
}