abstract class Car
{
    public abstract void drive();
    public void playMusic()
    {
        System.out.println("Music Playing");
    }
    public void Wiper()
    {
        System.out.println("Wiping");
    }

}
class Scorpio extends Car
{
    @Override
    public void drive()
     {
        System.out.println("Driving");
      }
}

public class Abstract 
{
    public static void main(String[] args) 
    {
        Car obj = new Scorpio();
        obj.drive();
        obj.playMusic();
        obj.Wiper();
    }
}
