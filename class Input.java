import java.util.*;
class Input
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int ch=1;

        while(ch==1)
        {
            System.out.println("Press 1 for continue");
            System.out.println("Press 0 for Exit");
            ch=sc.nextInt();
        }
    }
}