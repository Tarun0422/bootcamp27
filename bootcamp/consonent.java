import java.util.Scanner;

class consonent
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string : ");
        String s = sc.nextLine();

        int c = 0;

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);

            if((ch>='a'&&ch<='z') || (ch>='A'&&ch<='Z'))
            {
                if(ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u'&&
                   ch!='A'&&ch!='E'&&ch!='I'&&ch!='O'&&ch!='U')
                {
                    c++;
                }
            }
        }

        System.out.println("Total consonants = " + c);
    }
}