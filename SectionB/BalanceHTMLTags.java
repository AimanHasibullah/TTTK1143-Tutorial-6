import java.util.*;
import java.util.regex.*;
public class BalanceHTMLTags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Matcher m = Pattern.compile("<\\s*(/?)\\s*([pbiu])\\s*>").matcher(sc.nextLine());
        Stack<String> s = new Stack<>();
        boolean ok = true;
        while (m.find()) {
            String tag = m.group(2);
            if (m.group(1).isEmpty()) s.push(tag);
            else if (s.empty() || !s.pop().equals(tag)) { ok = false; break; }
        }
        System.out.println(ok && s.empty() ? "Balance" : "Not balance");
    }
}
