public class Annimal
{
   void eat()
   {
       System.out.println("eating");
   }
}
class Dog extends Annimal
{
   void dog()
   {
       System.out.println("dogg !");
   }
}
class Tigerr extends Dog
{
    void tiger()
    {
        System.out.print("tiger and");
    }
}
class Mainn
{
    public static void main(String args[])
    {
        Tigerr t=new Tigerr();
        t.tiger();
        t.dog();
        t.eat();
    }
}
