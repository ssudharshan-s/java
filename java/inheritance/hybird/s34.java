import java.io.*;
import java.util.*;

class a1 {
    String a1;
    int a2;

    public void setdata() {
        System.out.println("Enter book name:");
        Scanner t = new Scanner(System.in);
        a1 = t.nextLine();
        System.out.println("Enter the book code:");
        a2 = t.nextInt();
    }
}

class a2 extends a1 {
    int b3;

    public void getdata() {
        System.out.println("No of days:");
        Scanner t = new Scanner(System.in);
        b3 = t.nextInt();
    }
}

class a3 extends a2 {
    public void display() {
        if (b3 == 10) {
            a2 = 0;
        } else if (b3 > 10 && b3 <= 20) {
            a2 = 30;
        } else if (b3 > 20 && b3 <= 30) {
            a2 = 300;
        } else if (b3 > 30 && b3 <= 60) {
            a2 = 500;
        } else {
            a2 = 1000;
        }
        System.out.println("Fine: " + a2);
    }
}

class s34
{
    public static void main(String[] args) throws IOException {
        a3 v = new a3();
        v.setdata();
        v.getdata();
        v.display();
    }
}