abstract class Home
{
    public abstract  void room();
    public abstract  void kitchen();
}
public class AnnnAbsInnerclass 
{
    public static void main(String[] args) 
    {
        Home obj = new Home() 
        {
          @Override
          public void room()
          {
            System.err.println("Bed");
          }
          @Override
          public void kitchen()
          {
            System.err.println("food");
          }
            
        };
        obj.room();
        obj.kitchen();
    }
}
