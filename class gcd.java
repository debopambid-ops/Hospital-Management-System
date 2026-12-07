import java.util.*;
class gcd
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 2 numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int n=0,m=0,p=0;
        if(a>b)
        {
            m=a;
            n=b;
        }
        else if(b>a)
        {
            m=b;
            n=a;
        }
        else
        {
            m=b;
            n=b;
        }
        for(int i=1;i<=m;i++)
        {
            if(a%i==0 && b%i==0 && i>p)
            {
                p=i;
            }
        }
        System.out.println("The Greatest common divisor for "+ a +" and "+ b + " is " + p);
    }
}