
public class method_overloading {

    static void foo() {
        System.out.println("Good morning bro!");
    }

    static void foo(int a) {
        System.out.println("good morning " + a + " bro!");
    }

    public static void main(String[] args) {

        foo();
        foo(3000);

    }
}
