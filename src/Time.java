import java.util.Scanner;

/*
The provided Java code represents a program that deals with time calculations using a `Time`
class. Here's a problem definition for this code:
1. Program Objective:
 The program's primary goal is to manipulate and display time values in terms of hours and
minutes.
2. Classes and Methods:
 - `Time` class:
 - `int hr, min`: Instance variables to store hours and minutes.
 - `void Set(int x, int y)`: Method to set the time using provided hour and minute values.
 - `void Set(Time obj1, Time obj2)`: Method to set the time by adding the hours and minutes
from two `Time` objects.
 - `void show()`: Method to display the time in hours and minutes and handle the conversion of
excess minutes to hours if necessary.
 - `TestA` class:
 - `main(String args[])`: The main method where program execution begins.
 - Creates instances of the `Time` class, sets time values, adds them, and displays the result.
3. Time Manipulation:
 - The `Time` class allows setting time using either direct hour and minute values or by adding
the hours and minutes from two `Time` objects.
4. Output Format:
 - The program displays the time in hours and minutes in the format "hr=X" and "min=Y," where
X and Y represent the hour and minute values, respectively
 */
public class Time
{
    int hr,min;
    void set(int x,int y)
    {
      this.hr=x;
      this.min=y;
    }
    void set(Time t1,Time t2)
    {
        Time t3=new Time();
        t3.hr=t1.hr+t2.hr;
        t3.min=t1.min+t2.min;

        if(t3.min>=60)
        {
            t3.hr=t3.hr+(t3.min/60);
            t3.min=t3.min%60;
        }
        show(t3.hr,t3.min);
    }
    void show(int a,int b)
    {
        System.out.println(a+" hour "+b+" minute");
    }
}
class TestA
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        Time t1=new Time();
        Time t2=new Time();
        System.out.println("Enter hours for t1 object :");
        int hr1=sc.nextInt();
        System.out.println("Enetr minuts for t1 object :");
        int min1=sc.nextInt();
        t1.set(hr1,min1);
        System.out.println("Enter hours for t2 object :");
        int hr2=sc.nextInt();
        System.out.println("Enetr minuts for t2 object :");
        int min2=sc.nextInt();
        t2.set(hr2,min2);
        Time t3=new Time();
        t3.set(t1,t2);
    }
}
