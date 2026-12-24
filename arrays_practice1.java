import java.util.Scanner;

public class arrays_practice1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many values do you want to enter? ");
        int size = scanner.nextInt();

        float[] marks = new float[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter value " + (i + 1) + ": ");
            marks[i] = scanner.nextFloat();
        }

        System.out.print("Enter the number to search for: ");
        float num = scanner.nextFloat();

        boolean isInArray = false;
        for (float element : marks) {
            if (num == element) {
                isInArray = true;
                break;
            }
        }

        if (isInArray) {
            System.out.println("The value is present in the array");
        } else {
            System.out.println("The value is not present in the array");
        }

        scanner.close();
    }
}