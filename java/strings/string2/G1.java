import java.io.*;
public class G1
{
public static void main(String[]args)
{
String str="java@techmind@infotech";
String[] arrOfStr=str.split("@");
for(String a:arrOfStr)
System.out.println(a);
}
}