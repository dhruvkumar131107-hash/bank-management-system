
import java.util.Scanner;

public class Car {
    String make;
    String model;
    int year;
    String couler;
    boolean rented;

    Car(String make, String model, int year, String couler) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.couler = couler;

    }

    void setRented(boolean rented) {
        this.rented = rented;
    }

    boolean isRented() {
        return rented;
    }
}

class EconomyCar extends Car {
    EconomyCar(String make, String model, int year, String color) {
        super(make, model, year, color);
    }
}

class LuxuryCar extends Car {
    LuxuryCar(String make, String model, int year, String color) {
        super(make, model, year, color);
    }
}

class Customer {
    String name, address, phone, email;
    Car rentedCar;

    Customer(String n, String add, String pn, String mail) {
        this.name = n;
        this.address = add;
        this.phone = pn;
        this.email = mail;
    }

    void getRentedCar() {

    }

    boolean setRentedCar(boolean rented) {
        return rented;
    }
}

class RentalSystem {
    int numCars, numCustomers;
    Car c;
    Scanner sc = new Scanner(System.in);

    RentalSystem(int cars, int customers) {
        this.numCars = cars;
        this.numCustomers = customers;
    }

    Car cp[] = new Car[numCars];
    Customer cs[] = new Customer[numCustomers];

    void addCar(Car c[]) {
        for (int i = 0; i < c.length; i++) {
            System.out.println("Enter details for car " + (i + 1) + " :");
            System.out.print("Enter compony name who make  :");
            String mk = sc.nextLine();
            System.out.print("Enter model  :");
            String model = sc.nextLine();
            System.out.print("Enter couler :");
            String clr = sc.nextLine();
            System.out.print("Enter year :");
            int y = sc.nextInt();
            System.out.print("Is car rented ?(true/false) :");
            boolean d = sc.nextBoolean();
            c[i] = new Car(mk, model, y, clr);
            c[i].setRented(d);
            sc.nextLine();
        }
        System.out.println("------------------ Car's added succesfully !! ---------------------------");
    }

    void removeCar(Car c[])
    {
        System.out.println("Enter car year that you want to remove :");
        int yearrrr = sc.nextInt();
        boolean removed=false;
        for (int i = 0; i < c.length; i++)
        {
            if (c[i].year == yearrrr)
            {
                for (int j = 0; j < c.length; j++)
                {
                    for (int k = i; k < c.length - 1; k++)
                    {
                        c[k] = c[k + 1];
                    }
                    c[c.length - 1] = null;
                    removed=true;
                    break;
                }
            }
        }
        if(removed==true)
        {
        System.out.println("car removed !");
        }
        else
        {
            System.out.println("Not Removed !");
        }
    }

    void addCustomer(Customer cs[])
    {
        for (int i = 0; i < cs.length; i++)
        {
            System.out.println("Enter details of customer " + (i + 1) + " :");
            System.out.print("Enter name :");
            String name = sc.nextLine();
            System.out.print("Enter addresss :");
            String add = sc.nextLine();
            System.out.print("Enter phone number :");
            String pn = sc.nextLine();
            System.out.print("Enter e-mail :");
            String mail = sc.nextLine();
            cs[i] = new Customer(name, add, pn, mail);
        }
    }

    void rentCar(Customer custmor)
    {

    }

    void returnCar(Customer customer) {

    }

    void displayAvailbleCars(Car c[])
    {
        for (int i = 0; i < c.length; i++)
        {
            if(c[i] != null)
            {
            System.out.println("* Availble car " + (i + 1) + " Deatils :");
            System.out.println("MAKE      :" + c[i].make);
            System.out.println("MODEL     :" + c[i].model);
            System.out.println("YEAR      :" + c[i].year);
            System.out.println("COULER    :" + c[i].couler);
            System.out.println("----------------------------------------------------");
            }
        }
    }

    void displayRentedCars(Car c[])
    {
        for (int i = 0; i < c.length; i++)
        {
            if (c[i].isRented() == true&& c[i]!=null)
            {
                System.out.println("MAKE      :" + c[i].make);
                System.out.println("MODEL     :" + c[i].model);
                System.out.println("YEAR      :" + c[i].year);
                System.out.println("COULER    :" + c[i].couler);
                System.out.println("----------------------------------------------------");
            }
        }
    }
}
class MainCar {
    public static void main(String args[])
    {
        System.out.println("=== IN THIS SYSTEM WE HAVE 2 CARS TOTAL ADN ADD 2 CUSTOMERS =========");
        Scanner sc = new Scanner(System.in);
        int choice;
        RentalSystem s = new RentalSystem(2, 2);
        Car c[] = new Car[2];
        Customer cs[] = new Customer[2];
        do {
            System.out.println("1.add Car :\n" +
                    "2.add Customer :\n" +
                    "3.remove car :\n" +
                    "4. Display available cars.\n" +
                    "5. Display rented cars.\n" + "6.Exit System");
            System.out.print("Enter choice :");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    s.addCar(c);
                    break;
                case 2:
                    s.addCustomer(cs);
                    break;
                case 3:
                    s.removeCar(c);
                    break;
                case 4:
                    s.displayAvailbleCars(c);
                    break;
                case 5:
                    s.displayRentedCars(c);
                    break;
                case 6:
                    System.out.println("-----------------------------------------------------------------");
                    break;
            }
        }
        while (choice != 6);
    }
}
