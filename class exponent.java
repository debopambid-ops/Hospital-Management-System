import java.util.*;
class exponent
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter base:");
        int b=sc.nextInt();
        System.out.println("Enter exponent:");
        int e=sc.nextInt();
        int n=1;
        for(int i=1;i<=e;i++)
        {
            n=n*b;
        }
        System.out.println(b+" raised to the power "+e+" is "+n);
    }
}