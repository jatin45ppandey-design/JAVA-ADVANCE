import java.util.Scanner;
public class MultipleException {
    public static void main(String[] args) {
    
        int result = 0;
        int element = 0;
        
        int[] arr = new int[3];
        arr[0]=1;
        arr[1]=12;
        arr[2]=14;
        try (Scanner inp = new Scanner(System.in)) 
        {
            System.out.print("Enter number1: ");
            int i = inp.nextInt(); 
            
            System.out.print("Enter number2: ");
            int j = inp.nextInt();   

            result = i / j;
            System.out.print("Enter index of array: ");
            int k = inp.nextInt();   
            
            element = arr[k]; 
            if (j == 0)
                throw new java.lang.Exception("I dont want to print zero");
        } 
        catch (ArithmeticException e) {
            System.out.println("Not divided by 0");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Consider size of array");
        } 
        catch (java.lang.Exception e) {
            result = 3;
            System.out.println("Default output");
        }

        System.out.println(result);
        System.out.println(element);
    }
}