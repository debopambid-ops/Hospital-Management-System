import java.util.*;
class table
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int p=1;
        for (int i=0; i<=10; i++)
        {
            p=i*n;
            System.out.println(n+" "+i+"'s are "+p);
        }
    }
}