/*
1. Program Objective:
 The program's primary goal is to calculate the sum of two distances (in kilometers and meters)
and display the result in a user-readable format.
2. Classes and Methods:
 - `Distance` class:
 - `int km, m`: Instance variables to store kilometers and meters.
 - `Scanner sc`: Used to take input from the user.
 - `void get()`: Method to input distance values from the user.
 - `void show(int a, int b)`: Method to display the distance in kilometers and meters.
 - `Distance add(Distance obj1, Distance obj2)`: Method to add two distances and return the
result as a new `Distance` object.
 - `run` class:
 - `main(String args[])`: The main method where the program execution begins.
 - Creates instances of the `Distance` class, takes input for two distances, calculates their sum,
and displays the result.
3. Input and Output:
 - The program prompts the user to input two distances: one in kilometers and another in meters
(or 0 if no meters are present).
 - After input, it calculates the sum and displays it in kilometers and meters.
4. Distance Calculation:
 - The `add` method of the `Distance` class takes two `Distance` objects, adds their kilometer and
meter values, and handles the carryover from meters to kilometers when necessary.
5. Output Format:
 - The program displays the sum of distances in the format "Distance = X.Y KM," where X is
kilometers, and Y is meters.
 */
import java.util.Scanner;

public class Distance
{
    int km,m;
    Scanner sc=new Scanner(System.in);

    void get()
    {
        System.out.println("Enter distance  in KM :");
        this.km=sc.nextInt();
        System.out.println("Enter distance in m :");
        this.m=sc.nextInt();
    }
    void add(Distance d1,Distance d2)
    {
       Distance d3=new Distance();
       d3.km=d1.km+d2.km;
       d3.m=d1.m+d2.m;
       if(d3.m>=1000)
       {
           d3.km=d3.km+(d3.m/1000);
           d3.m=(d3.m%1000);
       }
       d3.show(d3.km,d3.m);
    }
    void show(int a,int b)
    {
        System.out.println(a+"."+b+" km");
    }
}
class run
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        Distance d1=new Distance();
        Distance d2=new Distance();
        Distance d3=new Distance();
         d1.get();
         d2.get();
         d3.add(d1,d2);
    }
}
