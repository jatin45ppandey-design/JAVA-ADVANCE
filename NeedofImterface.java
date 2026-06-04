interface Computer
{
    void work();
}

class Application1 implements Computer
{
   @Override
   public void work()
   {
    System.out.println("App 1 is working ");
   }
}
class Application2 implements Computer
{
   @Override
   public void work()
   {
    System.out.println("App 2 is working ");
   }
}
class Developer
{
   public void work(Computer app)
   {
    app.work();
   }
}
public class NeedofImterface 
{
    public static void main(String[] args)
    {
        Computer App1 = new Application1();
        Computer App2 = new Application2();
       Developer project = new Developer();

        project.work(App1);
        project.work(App2);
    }
}