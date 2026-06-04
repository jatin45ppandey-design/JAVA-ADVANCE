import java.util.Scanner;
class Operation
{
     
      public int divide()
      {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter value 1 : ");
                int i = input.nextInt();
             System.out.print("Enter value 2 : ");
               int j = input.nextInt();
                return i/j;
        }   
      }
}

public class Exceptionss 
{
    public static void main ( String args[])
    {
       Operation obj = new Operation();
       try
       {
        obj.divide();
       }
       catch(ArithmeticException e)
       {
        System.err.println("Enter Valid Input...");
       }

    }
}
