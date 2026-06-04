
class ThrowDemo
{
    public void Hello() throws IndexOutOfBoundsException
    {
       int arr[]=new int[3];
       int element=arr[3];
        System.out.println(element);
    }
}
public class ThrowsDemo
{
     public static void main(String[] args) 
    {
        ThrowDemo obj = new ThrowDemo();
        try
        {
            obj.Hello();
        }
        catch(IndexOutOfBoundsException e)
        {
            System.err.println("Out of index call");
        }
    }
}
