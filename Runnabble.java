class Myth1 implements Runnable
{
    @Override
    public void run()
  {
    for (int i =0 ; i<10 ; i++)
    System.out.println("Thread 1 is running");

  }
}

public class Runnabble 
{
    public static void main(String[] args) {
        
      Myth1 obj1 = new Myth1();
      Thread t1 = new Thread(obj1);
      t1.start();
 
    // Using Lamda Expression

      Runnable obj2 = ()->
      {
    for (int i =0 ; i<10 ; i++)
    System.out.println("Thread 2 is running");
      };
      
      Thread t2 = new Thread(obj2);
      t2.start();
    }
}
