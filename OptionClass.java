import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionClass
 {
    public static void main(String[] args) {
        List <String> list = Arrays.asList("jatin","jain" , "panndey") ;
        Optional <String> name = list.stream()
                      .filter(str -> str.contains("t"))
                      .findFirst()
                      ;
        System.out.println(name.orElse("not found"));
    }
}
