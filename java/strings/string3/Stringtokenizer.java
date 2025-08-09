import java.io.*;
import java.util.*;
public class Stringtokenizer
{
public static void main(String[]args)
{
StringTokenizer st=new StringTokenizer("my name is Harish"," ");
while(st.hasMoreTokens())
{
System.out.println(st.nextToken());
}
}
}