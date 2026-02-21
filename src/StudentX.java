import java.util.Scanner;

public class StudentX {
    Scanner sc = new Scanner(System.in);
    int rolll;
    String name;
    double percentage;
    int marks[] = new int[4];
    String sub[] = {"maths", "phyiscs", "java", "python"};
    int total = 0;
    int Totall = 400;
    String mobileNumber;

    void addStudentdetails() {
        System.out.println("Enter roll no :");
        this.rolll = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter name     :");
        this.name = sc.nextLine();

        boolean valid = false;
        while (!valid) {
            System.out.println("Enter mobile number :");
            String y = sc.nextLine();
            if (y.length() == 10) {
                if (y.startsWith("99")) {
                    System.out.println("Valid mobile number !");
                    this.mobileNumber = y;
                    valid = true;
                    break;
                }
            }
            if (valid != true) {
                System.out.println("Inavlid mobile number Re enter please !");
            }
        }
        getMarks();
    }

    void getMarks() {
        for (int i = 0; i < marks.length; i++) {
            boolean valid = false;
            while (!valid) {
                System.out.println("Enter marks of " + sub[i] + " :");
                marks[i] = sc.nextInt();
                if (marks[i] <= 100 || marks[i] >= 0) {
                    valid = true;
                    break;
                }
                if (valid != true) {
                    System.out.println("Please enetr marks out of 100 !");
                }
            }
            total = total + marks[i];
        }
        this.percentage = calaculatePercentage();
    }

    double calaculatePercentage() {
        percentage = (total / Totall) * 100.0;
        return percentage;
    }

    void display() {
        System.out.println("STDUENT ROLL NO :" + rolll);
        System.out.println("STDUENT NAME    :" + name);
        for (int i = 0; i < marks.length; i++) {
            System.out.println(sub[i] + " marks =" + marks[i]);
        }
        System.out.println("PERCENTAGE      :" + percentage);
        System.out.println("--------------------------------------------------------------------------");
    }
    void search(StudentX s[])
    {
        System.out.println("Enter stdeunt rolll no :");
        int rol= sc.nextInt();
        for (int i = 0; i < s.length; i++)
        {
            if(s[i].rolll==rol)
            {
                s[i].display();
            }
        }
    }
}

class ClassStduentTution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students in your classes :");
        int n = sc.nextInt();

        StudentX s[] = new StudentX[n];   // making array of object N stduents object who have all methods and data memeber of stduenx classs
        int choice;
        do {
            System.out.println("1.add Student :");
            System.out.println("2.display all students data :");
            System.out.println("3.dispaly data by roll no (search) :");
            System.out.print("Enter choice :");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    for (int i = 0; i < s.length; i++) {
                        System.out.println("Enter Details for stduent " + (i + 1) + " :");
                        s[i] = new StudentX();
                        s[i].addStudentdetails();
                    }
                    break;
                case 2:
                    for (int i = 0; i < s.length; i++) {
                        System.out.println("Stduent " + (i + 1) + "Details :");
                        s[i].display();
                    }
                    break;
                case 3:
                    s[0].search(s);
                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:
                    System.out.println("-----------------------------------------------------------------");
                    break;
            }
        }
        while (choice != 6);
    }
}
