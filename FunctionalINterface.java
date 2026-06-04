@FunctionalInterface
interface Myinterface
{
    void show();
}
public class FunctionalINterface 
{
    public static void main(String[] args) 
    {
        @SuppressWarnings("Convert2Lambda")
        Myinterface obj = new Myinterface()
         {
             @Override
             public void show()
             {
                System.out.println("Showing....");
             }
         };

        obj.show();
         
        //LAMBDA EXPRESSION

        Myinterface obj1 = () -> System.out.println("Showing....");
        obj1.show();

    }
}
