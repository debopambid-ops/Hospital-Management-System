import java.util.*;
class solrec
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n+1;j++)
            {
                System.out.print("* ");
            }
        System.err.println();
        }
    }
}