import java.util.*;
public class BalanceSymbolChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();
        if (!input.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression"); return;
        }
        Stack<Character> s = new Stack<>();
        boolean ok = true;
        for (char c : input.toCharArray()) {
            if (c == '(' || c == '[') s.push(c);
            else if (c == ')' || c == ']') {
                if (s.empty() || s.pop() != (c == ')' ? '(' : '[')) { ok = false; break; }
            }
        }
        System.out.println(ok && s.empty() ? "Balance" : "Unbalance");
    }
}
