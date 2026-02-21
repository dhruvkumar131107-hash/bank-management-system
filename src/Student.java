/*
You are tasked with developing a simple Student Attendance Management System.
Below are the detailed requirements for the system:
1.Student Class:
Create a class named Student with the following attributes:
int studentId: to store the unique identifier for each student.
String studentName: to store the name of the student.
boolean[] attendance: to store the attendance status for each day.
Create methods within the Student class:
void setStudentId (int id): sets the student ID.
void setStudentName (String name): sets the student name.
void setAttendance (boolean[] newAttendance): sets the attendance array.

2.AƩendanceManager Class:
Create a class named AttendanceManager with the following functionalities:
double calculateAttendancePercentage (boolean[] attendance): calculates the attendance percentage
based on the provided array of attendance status.
void displayStudentAttendance(Student student): displays detailed information about a student, including
ID, name, attendance details for each day, and overall attendance percentage.
void sortStudentsByPercentage(Student[] students): sorts an array of students based on their attendance
percentages in ascending order.
3.Main Class:
Create a class named Main to execute the program.
Utilize a Scanner object to take user input for student information and attendance.
Create an array of Student objects to store information for five students.
Use the AttendanceManager class to perform operations such as marking attendance, calculating
percentages, and sorting students.
NOTE:
For each student, prompt the user to enter the student's name and mark attendance for three days.
The attendance status should be represented as true (present) or false (absent).
Ensure the program displays the student details, attendance status, and the calculated attendance After
inputting information for all students, sort the students in ascending order based on their attendance
percentages and display the sorted list.
Ensure that the program follows good coding practices, such as appropriate variable naming and
 */

import java.util.Scanner;

public class Student
{
    int studentId;
    String studentName;
    boolean attendence[] = new boolean[3];

    double attendence_percentage;

    void setStudentId(int id)
    {
        this.studentId = id;
    }

    void setStudentName(String name)
    {
        this.studentName = name;
    }
    void setAttendence(boolean newAttendece[])
    {
        this.attendence = newAttendece;
    }
}
class AttendanceManager extends Student
{

    double calculateAttendancePercentage(boolean[] attendance) {
        int present = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == true) {
                present++;
            }
        }
        attendence_percentage = (present / 3.0) * 100;
        return attendence_percentage;
    }

    void displayStudent(Student student) {
        System.out.println("stduent id   :" + student.studentId);
        System.out.println("stduent name :" + student.studentName);
        System.out.println("Attendence details :");
        for (int i = 0; i < 3; i++) {
            System.out.println("day " + (i + 1) + ": " + (student.attendence[i] ? " present " : " absent "));
        }
        System.out.println("Attendence percentage =" + student.attendence_percentage + " % ");
        System.out.println("-------------------------------------------------------------------------------------------");
    }

    void sortStudentsByPercentage(Student[] students) {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = i + 1; j < students.length; j++) {
                if (students[i].attendence_percentage > students[j].attendence_percentage) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
        System.out.println("Sorted by percentage (accending) :");
        for (Student s : students) {
            System.out.print(s.attendence_percentage + ",");
        }
    }
}

class Main {
    public static void main(String args[])
    {

        Scanner sc = new Scanner(System.in);
        System.out.println("------------------ Welcome stduent attendece managment system -------------------------");
        System.out.print("Enter number of students that you manage attendece : ");
        int n = sc.nextInt();

        Student s[] = new Student[n];
        AttendanceManager m = new AttendanceManager();

        for (int i = 0; i < s.length; i++)
        {
            s[i] = new Student();
            System.out.println("Enter details of student " + (i + 1) + " :");
            System.out.print("Enter ID :");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter name :");
            String name = sc.nextLine();
            s[i].setStudentId(id);
            s[i].setStudentName(name);

            boolean att[] = new boolean[3];
            for (int k = 0; k < 3; k++)
            {
                System.out.println("Is stduent" + (i + 1) + " present on day " + (k + 1) + " (true/false) : ");
                att[k] = sc.nextBoolean();
            }
            s[i].setAttendence(att);   // attendnce array set in stduent classs
            s[i].attendence_percentage = m.calculateAttendancePercentage(s[i].attendence);
        }
        for(int i=0;i<n;i++)
        {
             m.displayStudent(s[i]);
        }
    }
}