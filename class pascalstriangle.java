class pascalstriangle
{
    public static void main(String args[])
    {
        int n=5,p=1;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++)
            {
                System.out.println(p+" ");
                p=p*11;
                break;
            }
            System.out.println();
        }
    }
}