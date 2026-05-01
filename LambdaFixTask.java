@FunctionalInterface
interface NumberChecker{
    boolean check(int number);
    default void printResult(int n){
        System.out.println(n + " is even: " + check(n));
    }
}

public class LambdaFixTask{
    public static void main(String[] args){
        NumberChecker isEven = number -> number % 2 == 0;
        System.out.println(isEven.check(10));
    }
}
