import java.util.*;
class cumustrings
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 strings:");
        String a=sc.next();
        String b=sc.next();
        String c=a+b;
        System.out.println(c.length());

        sc.close();
    }
}