import java.util.*;
public class PostfixMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();
        if (!input.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression"); return;
        }
        Stack<Integer> s = new Stack<>();
        for (String t : input.substring(0, input.length()-1).trim().split("\\s+")) {
            if (t.matches("\\d{1,3}")) s.push(Integer.parseInt(t));
            else {
                int b = s.pop(), a = s.pop();
                switch (t) {
                    case "+": s.push(a+b); break;
                    case "-": s.push(a-b); break;
                    case "*": s.push(a*b); break;
                    case "/": s.push(a/b); break;
                    default: throw new IllegalArgumentException(t);
                }
            }
        }
        System.out.println(s.pop());
    }
}
