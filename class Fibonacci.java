import java.util.*;
class Fibonacci
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int m=sc.nextInt();
        int n=0;
        int p=1;
        for(int i=1;i<=m;i++)
        {
            System.out.print(n+" ");
            int q=n+p;
            n=p;
            p=q;
        }
    }
}