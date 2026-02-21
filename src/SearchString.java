import java.util.Scanner;

public class SearchString
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students in your class :");
        int n = sc.nextInt();
        sc.nextLine();
        String s[] = new String[n];
        for (int i = 0; i < s.length; i++) {
            System.out.println("Enter roll no " + (i + 1) + " name :");
            s[i] = sc.nextLine();
           }
        boolean found=false;
        while (!found)
        {
            System.out.println("Enter stduent name that you want to search :");
            String str = sc.nextLine();
            for (int i = 0; i < s.length; i++)
            {
                if (s[i].equals(str) || s[i].equalsIgnoreCase(str))
                {
                    System.out.println("stduent found his/her roll no  =" + (i+1));
                    found=true;
                    break;
                }
            }
            if(found!=true)
            {
                System.out.println("stduent not found re-Enter name ! ");
            }
        }
    }
}
