class palnumpyr
{
    public static void main(String args[])
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=0;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(int l=i; l>=1; l--)
            {
                System.out.print(l + " ");
            } 
            for(int k=2;k<=i;k++)
            {
                System.out.print(k + " ");
            }
        System.out.println();
        }
    }
}