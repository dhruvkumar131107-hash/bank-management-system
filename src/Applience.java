public class Applience
{
    void powerOn()
    {
        System.out.println("Power button on ");
    }
}
class WashingMachine extends Applience
{
    void washCloths()
    {
        System.out.println(" washing machine whashesh cloths !!");
    }
}
class SmartWashingMachine extends WashingMachine
{
    void connectWifi()
    {
        System.out.println("wifi connected !");
    }
}
class SSs
{
    public static void main(String args[])
    {
          Applience p=new Applience();
          p.powerOn();
          SmartWashingMachine s=new SmartWashingMachine();
          s.connectWifi();
          s.washCloths();
    }
}
