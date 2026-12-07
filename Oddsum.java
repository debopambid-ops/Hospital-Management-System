//Write a function to print the sum of all odd numbers from 1 to n.
import java.util.*;
class oddsum
{
    public static void main(java.lang.String[] args)
    {
      try (Scanner sc = new Scanner(System.in))
      {
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int sum=0;
        for(int i=1; i<=n; i++)
        {
          if(i%2==1)
          {
              sum=sum+i;
          }
        }
        System.out.println(sum);
      }
    }
}