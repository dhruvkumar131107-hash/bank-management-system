import java.util.Scanner;

public class Employee
{
    String name;
    double salary;
    int expirince_years;
    Scanner sc = new Scanner(System.in);

    void work()
    {
        System.out.println("Emoployee name is " + name + " his expirence is " + expirince_years);
        System.out.println("So salary is " + salary);
    }
}

class Manager extends Employee
{
    Manager()
    {
        System.out.println("Enter manger name ");
        this.name=sc.nextLine();  // this.name=m.name
        System.out.println("Enetr salary :");
        this.salary=sc.nextDouble();
        System.out.println("expirince :");
        this.expirince_years= sc.nextInt();
    }
}

class Coder extends Employee
{
    Coder()
    {
        System.out.println("Enter coder name ");
        this.name=sc.nextLine();
        System.out.println("Enetr salary :");
        this.salary=sc.nextDouble();
        System.out.println("expirince :");
        this.expirince_years= sc.nextInt();
    }
}
class MainE {
    public static void main(String[] args) {
        Manager m = new Manager();
        Coder c = new Coder();
        m.work();
        c.work();
    }
}
