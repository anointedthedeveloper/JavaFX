package Session9;
import java.util.Stack;
public class PostfixDemo {
    public static void main(String[] args) {
        String exp = "3 4 + 5 *";
        Stack<Integer> stack = new Stack<>();
        String[] parts = exp.split(" ");
        for (String p : parts) {
            if (p.equals("+")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a + b);
            }
            else if (p.equals("-")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a - b);
            }
            else if (p.equals("*")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a * b);
            }
            else if (p.equals("/")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a / b);
            }
            else {
                stack.push(Integer.parseInt(p));
            }
        }
        System.out.println("Result: " + stack.pop());
    }
}
