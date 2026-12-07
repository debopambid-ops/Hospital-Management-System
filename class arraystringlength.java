import java.util.*;
class arraystringlength
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size:");
        int size=sc.nextInt();
        String s[]=new String[size];
        System.out.println("Enter Strings:");
        int c=0;
        for(int i=0; i<size; i++)
        {
            s[i]=sc.next();
            c += s[i].length();
        }
        System.out.println(c);
    }
}