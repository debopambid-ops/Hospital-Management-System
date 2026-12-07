import java.util.*;
class Searchdoublearray
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter row and column number:");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int matrix[][]=new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                matrix[i][j]=sc.nextInt();

            }
        }
        System.out.println("Enter a number to search");
        int x=sc.nextInt();
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<m; j++)
            {
                if(x==matrix[i][j])
                {
                    System.out.println(x+" is found at ("+i+","+j+")");
                }
            }
        }
    }
}