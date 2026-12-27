import java.util.*;

public class string_builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);            // Tony

        // char at index 0
        System.out.println(sb.charAt(0));  // T

        // set char at index: changes the text in place, returns nothing
        sb.setCharAt(0, 'P');
        System.out.println(sb);            // Pony

        // insert a character at index 2
        sb.insert(2, 'n');
        System.out.println(sb);            // Ponny

        // delete characters from index 2 up to (not including) index 4
        sb.delete(2, 4);
        System.out.println(sb);            // Poy
    }
}
//.append function is used to make changes in the given string
// .length will find length of string