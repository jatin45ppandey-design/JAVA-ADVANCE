interface Myinterface
{
    void run();
    void walk();
}

class Myclass implements Myinterface
{
    @Override
    public void run()
    {
        System.out.println("Running");
    }
    @Override
    public void walk()
    {
        System.out.println("walking");
    }
}

public class Interface
{
    public static void main(String[] args)
    {
        Myclass obj = new Myclass();
        obj.run();
        obj.walk();
    }
}
