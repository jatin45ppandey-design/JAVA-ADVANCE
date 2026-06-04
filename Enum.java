enum Status 
{
    Ready,Running,Terminated,Waiting
}
public class Enum
{
    public static void main(String[] args)
    {
       Status s = Status.Ready;
       System.out.println(s);
       Status[] ss = Status.values();
       for ( Status st : ss )
       {
        System.out.println(st);
       }

    }
}
