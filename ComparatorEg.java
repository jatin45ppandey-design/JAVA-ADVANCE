import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorEg {
    public static void main(String[] args) {
        
        // Student POJO
        class Student {
            String name;
            int age;

            public Student(int age, String name) {
                this.age = age;
                this.name = name;
            }

            @Override
            public String toString() {
                return "Student [age=" + age + ", name=" + name + "]";
            }
        }

        // Comparator 1: Sorts integers based on their last digit
        class MyComp1 implements Comparator<Integer> {
            @Override
            public int compare(Integer i, Integer j) {
                return Integer.compare(i % 10, j % 10);
            }
        }
          
        // Comparator 2: Sorts students based on their age
        class MyComp2 implements Comparator<Student> { 
            public MyComp2() {
            }

            @Override
            public int compare(Student i, Student j) {
                
                return Integer.compare(i.age, j.age); 
            }
        }

       
        Comparator<Integer> comp1 = new MyComp1();
        Comparator<Student> comp2 = new MyComp2();

        // Testing the Integer comparator
        List<Integer> list = Arrays.asList(22, 34, 45, 56, 67);

        Collections.sort(list, comp1);
       
        System.out.println("Sorted Integers (by last digit):");
         System.out.println(list);


        List<Student> stud = new ArrayList<>();
        stud.add(new Student(21, "Jatin"));
        stud.add(new Student(42, "efefn"));
        stud.add(new Student(23, "Jfen"));
        stud.add(new Student(52, "reftin"));

        
        Collections.sort(stud, comp2);
        System.out.println("Sorted Students (by age):" + stud.toString());
        
    }
}