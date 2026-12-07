import java.util.*;
class funcprod
{
    public static int PrintProduct(int a, int b)
    {   
        int product=a*b;
        return product;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter 2 numers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int product=PrintProduct(a,b);
        System.out.println(product);

        sc.close();
    }
}