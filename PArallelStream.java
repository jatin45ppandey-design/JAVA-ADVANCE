
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PArallelStream 
{
    public static void main(String[] args) {
          int size = 10000;
          List<Integer> list = new ArrayList<>(size);
          Random ran = new Random();
           for(int i =1 ; i<=size;i++)
           {
            list.add(ran.nextInt(100));
           }
        
          long startSeq1= System.currentTimeMillis();

        int sum1 = list.stream()
                   .map(i ->
                    {
                      try 
                      {
                         Thread.sleep(1);
                      } catch (InterruptedException e)
                       {
                         Thread.currentThread().interrupt();
                       }
                        return i * 2;
                    }

                   )
                   .mapToInt(i -> i)
                   .sum();
          long endSeq1= System.currentTimeMillis();


        long startSeq2= System.currentTimeMillis();

        int sum2 = list.parallelStream()
                   .map(i ->
                    {
                      try 
                      {
                         Thread.sleep(1);
                      } catch (InterruptedException e)
                       {
                         Thread.currentThread().interrupt();
                       }
                        return i * 2;
                    }
                   )
                   .mapToInt(i -> i)
                   .sum();
        long endSeq2= System.currentTimeMillis();

        System.out.println(sum1 + "   " + sum2);
        System.out.println("Sequence 1 : " + (endSeq1-startSeq1));
        System.out.println("Sequence 2 : " + (endSeq2-startSeq2));



    }
}
