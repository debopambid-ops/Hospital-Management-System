import java.util.*;
class funcsum
{
    public static int PrintSum(int a, int b)
    {   
        int sum=a+b;
        return sum;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter 2 numers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=PrintSum(a,b);
        System.out.println(sum);

        sc.close();
    }
}