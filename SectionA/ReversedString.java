import java.util.*;
public class ReversedString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> s = new Stack<>();
        for (char c : sc.nextLine().toCharArray()) s.push(c);
        while (!s.empty()) System.out.print(s.pop());
        System.out.println();
    }
}
