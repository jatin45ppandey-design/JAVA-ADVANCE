import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;


public class Foreachmethod 
{
    public static void main(String[] args) 
    {
    //   Consumer<Integer> cons = new Consumer<>()
    //    {
    //     public void accept(Integer n)
    //     {
    //       System.out.println(n);
    //     }
    //    };

    // Using Lamda Expression

         Consumer<Integer> cons = n -> System.out.println(n);

        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        list.forEach(cons);

        // Normal Transversing

    // for (Integer integer : list)
    // {
    //     System.out.println(integer);
    // }
    
    }
}
