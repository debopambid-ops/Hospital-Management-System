import java.util.*;
class namearray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size: ");
        int size=sc.nextInt();
        String[] names=new String[size];
        System.out.println("Enter "+size+" names:");
        for(int i=0;i<size;i++)
        {
            names[i]=sc.next();
        }
        for(int i=0;i<names.length;i++)
        {
            System.out.println("Name "+(i+1)+" is: "+names[i]);
        }
    }
}