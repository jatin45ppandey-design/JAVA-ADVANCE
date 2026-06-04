class Laptop
{
    public void run()
    {
        System.out.println("Game");
    }
}
public class AnnonymousInnerClass
{
    public static void main(String[] args) 
    {
       Laptop obj = new Laptop()
       {
        @Override
        public void run()
        {
          System.out.println("Study");
        }
       };
       obj.run();
        
    }
}
