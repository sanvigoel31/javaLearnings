//using while loop
public class factorial{
    public static void main(String[] args){
        int n = 5;
        int i =1;
        int factorial = 1;
        while(n<=5){
            factorial = factorial*i;
            i++;
        }System.out.println(factorial);
    }
}
// using for loop
public class factorial {
    public static void main(String[] args) {
        int n = 5;
        int factorial = 1;
        for (int i = 1; i <= 5; i++) {
            factorial = factorial * i;
            i++;
        }
        System.out.println(factorial);
    }
}