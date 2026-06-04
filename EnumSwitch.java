public class EnumSwitch 
{
    public static void main(String[] args)
    {
       Status s = Status.Running;
       switch(s)
       {      
        case Running -> System.out.println("Running");
        case Ready -> System.out.println("Ready");
        case Waiting -> System.out.println("Waiting");
        default -> {}  
       } 
    }
}
