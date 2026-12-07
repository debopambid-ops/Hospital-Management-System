import java.util.*;
class hollowbutterfly
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {   for(int k=1;k<=i;k++)
            {
                if (k==i||k==1)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                if (k==i||k==1)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
        System.out.println();
        }
        for(int i=n;i>=1;i--)
        {   for(int k=1;k<=i;k++)
            {
                if (k==i||k==1||k==n)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                if (k==i||k==1||k==n)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }    
            System.out.println();
        }
    }
}