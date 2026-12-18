import java.util.*;
public class BalanceSymbolChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> s = new Stack<>();
        boolean balanced = true;
        for (char c : sc.nextLine().toCharArray()) {
            if ("([{".indexOf(c) >= 0) s.push(c);
            else if (")]}".indexOf(c) >= 0) {
                if (s.empty() || s.pop() != "([{".charAt(")]}".indexOf(c))) { balanced = false; break; }
            }
        }
        System.out.println(balanced && s.empty() ? "Balanced" : "Not balanced");
    }
}
