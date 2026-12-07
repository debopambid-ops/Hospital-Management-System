class Backtracking
{
    public static void printpermutation(String str, String perm)
    {
        if(str.length()==0)
        {
            System.out.println(perm);
            return;
        }
        for(int i=0; i<str.length(); i++)
        {
            char currChar = str.charAt(i);
            String newstr = str.substring(0,i) + str.substring(i+1);
            printpermutation(newstr, perm+currChar);

        }
    }
    public static void main(String args[])
    {
        String str = "ABC";
        printpermutation(str, "");
    }
}