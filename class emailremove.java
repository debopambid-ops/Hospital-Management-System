import java.util.*;
class emailremove
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a email ID:");
        String s=sc.next();
        String result="";
        for(int i=0; i<s.length(); i++)
        {
            if(s.charAt(i)=='@')
            {
                break;
            }
            else
            {
                result += s.charAt(i);
            }
        }
        System.out.println(result);
    }
}