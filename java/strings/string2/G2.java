import java.io.*;
public class G2
{
public static void main(String[]args)throws IOException
{
String str="Java@Techmind@infotech";
String[] arrOfStr=str.split("@",2);
for(String a: arrOfStr)
System.out.println(a);
}
}