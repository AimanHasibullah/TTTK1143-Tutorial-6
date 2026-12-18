import java.util.*;
import java.util.regex.*;
public class InfixPostfixConverter {
    static int priority(String op) {
        return op.equals("*") || op.equals("/") ? 2 : op.equals("+") || op.equals("-") ? 1 : 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Matcher m = Pattern.compile("\\d+|[()+*/-]").matcher(sc.nextLine().replace('–', '-'));
        Stack<String> s = new Stack<>();
        List<String> out = new ArrayList<>();
        while (m.find()) {
            String t = m.group();
            if (t.matches("\\d+")) out.add(t);
            else if (t.equals("(")) s.push(t);
            else if (t.equals(")")) {
                while (!s.peek().equals("(")) out.add(s.pop());
                s.pop();
            } else {
                while (!s.empty() && priority(s.peek()) >= priority(t)) out.add(s.pop());
                s.push(t);
            }
        }
        while (!s.empty()) out.add(s.pop());
        System.out.println(String.join(" ", out));
    }
}
