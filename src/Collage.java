/*
Write a JAVA program that executes following Result System.

•TASK 1 :
Create a class College. Create a method login for a new faculty entering marks first time. Login method first
displays message "Welcome to Online Result Portal". Faculty must Login with the default password 1234. If
password entered does not match with the default password, the screen displays "Invalid Password" and
provides chance to re-enter the password. The total number of attempts must be only 2. After 2 wrong
attempts the screen must display the message "Your account is locked for 1 hour" and exit from the
program.

{
If the password matches with the default password,display message "Successful Login". The next step must
need to be to change the default password using method resetPassWord. resetPassWord method first
displays message "Reset Password". New entered password must satisfy below conditions:
1. Password length must be 4 digits only. (Ex: 2134) :
2. It should have only digits :
3. No alphabet or space or special characters allowed  :
If password not entered as per above condition then display message "Invalid combination, enter valid
password". This method must execute until password changed successfully.
•TASK 2 :
After successfully changing the password, call a method enterMarks to enter marks of 5 students for three
subjects Maths, Physics and Java using set method. Maximum marks for each subject is 25. Create method
enterMarks by passing array as argument. Declare at least 5 students.
•TASK 3 :
Create method calculateSubjectTotal by using call by reference concept. Calculate percentage of three
subjects. Create method display to print percentage of each subject. Create method subjectRanking to find
Highest ranking subject based on percentage by using call by value concept. Last statement of program
should Print message: "Highest Result is in subject : (Subject Name) ".
EX: Highest Result is in subject : Maths
Use above all created methods.
 }
 */

import java.util.Scanner;

public class Collage {
    int count = -1;
    Scanner sc = new Scanner(System.in);
    String defaultPass = "1234";

    int marks[] = new int[3];

    String sub[] = {"physics", "maths", "java"};

    void login()
    {
        boolean flag = true;
        while (flag)
        {
            System.out.println("-------------------------<<  Welcome to Online Result Portal  >>----------------------------");
            System.out.print("Enter password to login :");
            String pass = sc.nextLine();
            if (pass.equals(defaultPass)) {
                System.out.println("Successfull login !");
                resetPassWord();
                enteringMarks();

            }
            else
            {
                System.out.println("Incorrect password !");
                count++;
                if (count < 2) {
                    continue;
                } else {
                    System.out.println("your account is locked for 1 hour !!");
                    flag = false;
                }
            }
        }
    }

    void resetPassWord()
    {
        System.out.println("--------------------------- ResetPassWord --------------------------------------");
        System.out.print("Enter new default password to reset :");
        this.defaultPass = sc.nextLine();

        if (defaultPass.length() == 4)
        {
            for (int i = 0; i < 4; i++)
            {
                if (defaultPass.charAt(i) >= '0' && defaultPass.charAt(i) <= '9')
                {
                    System.out.println("passsword updeted !");
                    break;
                }
            }
        }
        else
        {
            System.out.println("Incorrect formate of new password !");
        }
    }

    void enteringMarks()
    {
        for (int i = 0; i < 5; i++)   // for 5 students
        {
            System.out.println("Enter marks for student " + (i + 1) + " out of 25 :");
            for (int j = 0; j < 3; j++)
            {
                System.out.print("Enter marks of " + sub[j] + " :");
                marks[j] = sc.nextInt();
            }
        }

        for(int i=0;i<5;i++)
        {
                calculateSubjectTotal(marks);
        }
        subjectRanking();
    }

    void calculateSubjectTotal(int marks[])
    {
        double per = 0;
        double total = 0;
        for (int i = 0; i < marks.length; i++)
        {
            total = total + marks[i];
            per = (total / 75.0) * 100;
        }
        printPercentage(per);
    }
    void printPercentage(double per)
    {
            System.out.println("percentage "+per);
    }
    void subjectRanking()
    {
        int max_ranking = marks[0];
        for (int i = 0; i < 5; i++)
        {
            if (marks[i] > max_ranking)
            {
                max_ranking = marks[i];
                System.out.println("max ranking subject :" + sub[i]);
            }
        }
    }
}

class mainkk {
    public static void main(String args[]) {
        Collage c = new Collage();
        c.login();
        c.subjectRanking();
    }
}
