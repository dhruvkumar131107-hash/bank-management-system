public class Person
{
  String name;
  void displayName()
  {
      System.out.println("name :"+name);
  }
}
class Student2 extends Person
{
  int roll;
  void displayRoll()
  {
      System.out.println("roll no :"+roll);
  }
}
class  Mianjwhs
{
    public static void main(String args[])
    {
        Student2 s=new Student2();  // child object created
        s.name="dhruv prajapati";
        s.roll=18;
        s.displayName();
        s.displayRoll();
    }
}