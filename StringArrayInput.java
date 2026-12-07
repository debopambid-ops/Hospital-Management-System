import java.util.*;
class Substringarray
{
    public static void main(java.lang.String[] args)
    {
        try (Scanner sc = new Scanner(System.in))
        {
            StringBuilder sb = new StringBuilder();
            System.out.println("Enter range:");
            int range = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter strings:");
            for (int i = 0; i < range; i++)
            {
                sb.append(sc.nextLine());
            }
            System.out.println(sb);
        }
    }

}