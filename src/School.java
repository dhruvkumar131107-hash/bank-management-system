import java.util.Scanner;

public class School
{
    String name;
    int old;
    int num_of_students;

    School(String n,int o,int num)
    {
       this.name=n;
       this.num_of_students=num;
       this.old=o;
    }
    void show()
    {
        System.out.println(name+" "+num_of_students+" "+old);
    }
}
class MAinS
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        School s[]=new School[5];  // 5 objects stored boxsis

        for(int i=0;i<s.length;i++)
        {
            System.out.println("Enter details for school "+(i+1)+" :");
            System.out.print("name :");
            String n=sc.nextLine();
            System.out.print("Old :");
            int old=sc.nextInt();
            System.out.print("Number of stduents :");
            int num=sc.nextInt();
            sc.nextLine();
            s[i]=new School(n,old,num);    // i index object of scholl class is initizised
        }
        for(int i=0;i<s.length;i++)
        {
            s[i].show();
        }
    }
}
