@FunctionalInterface
interface MathOperation { 
    int add(int i, int j);
}

public class LamdaExp {
    public static void main(String[] args) {
        
        MathOperation obj = (i, j) -> i + j; 
        
        int result = obj.add(4, 6);
        System.out.println("The sum is: " + result);
    }
}
