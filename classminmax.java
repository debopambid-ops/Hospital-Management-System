import java.util.*;
class maxminarray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size: ");
        int size=sc.nextInt();
        int numbers[]=new int[size];
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        System.out.println("Enter numbers:");
        for(int i=0;i<size;i++)
        {
            numbers[i]=sc.nextInt();
        }
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]<min)
            {
                min=numbers[i];
            }
            else if(numbers[i]>max)
            {
                max=numbers[i];
            }
        }
        System.out.println("Minimum value: "+min);
        System.out.println("Maximum value:"+max);

        sc.close();
    }
}