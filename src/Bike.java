public class Bike
{
    void running()
    {
        System.out.println("Bike is running !");
    }
}
class Buggati extends Bike
{
    void running()
    {
        super.running();
        System.out.println("Buggati is running ☠️");
    }
}
class MainE23
{
    public static void main(String[] args)
    {
       Bike b=new Buggati();
        b.running();
    }
}