import java.util.*;
class AscendingArray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int size=sc.nextInt();
        int numbers[]=new int[size];
        for(int i=0;i<size;i++)
        {
            numbers[i]=sc.nextInt();
        }
        int c=0;
        for(int i=0; i<numbers.length-1; i++)
        {
            if(numbers[i]>numbers[i+1])
            {
                c++;
            }
        }
        if(c>=1)
        {
            System.out.println("The numbers are not in Ascending order.");
        }
        else
        {
            System.out.println("The numbers are in Ascending order.");
        }
    }
}