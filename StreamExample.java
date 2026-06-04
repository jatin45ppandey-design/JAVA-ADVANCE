
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamExample
{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(8,2,3,5,4,6,7,1,9);
        Stream<Integer> s1 = list.stream();
        list.stream()
            .sorted()
            .forEach(n -> System.out.println(n));
            System.out.println(s1.toList());
    }
}