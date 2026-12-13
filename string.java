import java.util.Scanner;
public class string {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        System.out.println(st);

        System.out.println(st.substring(1));
        System.out.println((st.substring(1,4)));
        System.out.println(st.replace("r","p"));




    }
}