
    import java.io.*;
    import java.util.*;
    class s
    {
        String x;
        int b;
        public void display()
        {
             Scanner t=new Scanner(System.in);
            System.out.println("Enter a book name");
            x=t.nextLine();
             System.out.println("Enter a book code");
            b=t.nextInt();
        }
        }
        class s1 extends s
        {
             int z,a;
        public void data()
        {
            System.out.println("Enter a days");
            Scanner t=new Scanner(System.in);
            z=t.nextInt();
           if(a<10)
            {
                  System.out.println("0");
            }
            else if(a>=10&& a<20)
            {
                  System.out.println("100");
            }
            else if(a>=20&&a<60)
            {
                  System.out.println("200");
            }
             else if(a<60)
            {
                  System.out.println("500");
            }
            else
            {
                System.out.println("invalid");
            }

            }
            
        }   
        class ss1
        {
            public static void main(String []args)throws IOException
            {
                s1 v=new s1();
                v.display();
                v.data();
            }
        }