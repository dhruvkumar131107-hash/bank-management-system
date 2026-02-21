/*
Create class animal with
staƟc final int NUM_LEGS = 4;
 static final int NUM_EARS = 2;
 static final int NUM_EYES = 2;
 static final int HAS_TAIL = 1;
create final method displayCharacterisƟcs() that shows above variables.
Create class Cow - which extends Animal
Try to override displayCharacterisƟcs().
If it is not able to override then create new method in Cow with name
displayAdditionalCharacteristics(). That shows Hi Cow Additional Characteristics in method.
Use object of Cow and try to call method of both classes.
 */

public class Animal
{
    static final int NUM_LEGS = 4;
    static final int NUM_EARS = 2;
    static final int NUM_EYES = 2;
    static final int HAS_TAIL = 1;

    final void displayCharcteristics()
    {
        System.out.println("Legs :"+NUM_LEGS);
        System.out.println("Ears :"+NUM_EARS);
        System.out.println("Eyes :"+NUM_EYES);
        System.out.println("Tail :"+HAS_TAIL);
    }
}
class Cow extends Animal
{
    void displayAdditionalCharacteristics()
    {
        System.out.println("Hi Cow Additional Characteristics in method.");
    }
}
class jas
{
    public static void main(String[] args)
    {
        Cow c=new Cow();
        c.displayAdditionalCharacteristics();
        c.displayCharcteristics();
    }
}
