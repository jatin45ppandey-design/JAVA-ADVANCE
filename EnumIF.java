enum Status 
{
    Ready,Running,Terminated,Waiting
}
public class EnumIF
{
    public static void main(String[] args)
     {
        Status s = Status.Ready;
        if (s == Status.Running)
        {
          System.out.println("Running");
        }
        if (s == Status.Ready)
        {
          System.out.println("Ready");
        }
        if (s == Status.Terminated)
        {
          System.out.println("Terminated");
        }

    }
}

