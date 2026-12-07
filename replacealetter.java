import java.util.*;
class replacealetter
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string:");
        String s=sc.next();
        String result="";
        for(int i=0; i<s.length(); i++)
        {
            if(s.charAt(i)=='e')
            {
                result += 'i';
            }
            else
            {
                result += s.charAt(i);
            }
        }
        System.out.println(result);

        sc.close();
    }
}