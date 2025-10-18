
import java.util.*;

public class Calculator {

    Stack<Double> nums;
    Stack<String> opers;

    public Calculator() {
        nums = new Stack<>();
        opers = new Stack<>();
    }

    // Evaluate an infix arithmetic expression with + - * / and parentheses
    public double evaluate(String expr) {
        nums.clear();
        opers.clear();
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<expr.length();i++){
            char ch = expr.charAt(i);
            if (Character.isWhitespace(ch)) continue;
            if (Character.isDigit(ch) || ch=='.') {
                sb.append(ch);
                // peek ahead
                while (i+1<expr.length() && (Character.isDigit(expr.charAt(i+1)) || expr.charAt(i+1)=='.')) {
                    i++;
                    sb.append(expr.charAt(i));
                }
                nums.push(Double.parseDouble(sb.toString()));
                sb.setLength(0);
            } else if (ch=='(') {
                opers.push("(");
            } else if (ch==')') {
                while (!opers.isEmpty() && !opers.peek().equals("(")) applyOp();
                if (!opers.isEmpty() && opers.peek().equals("(")) opers.pop();
            } else { // operator
                String op = String.valueOf(ch);
                while (!opers.isEmpty() && precedence(opers.peek()) >= precedence(op)) {
                    applyOp();
                }
                opers.push(op);
            }
        }
        while (!opers.isEmpty()) applyOp();
        return nums.isEmpty()?0:nums.pop();
    }

    private int precedence(String op) {
        if (op.equals("+") || op.equals("-")) return 1;
        if (op.equals("*") || op.equals("/")) return 2;
        return 0;
    }

    private void applyOp() {
        if (nums.size()<2 || opers.isEmpty()) return;
        double b = nums.pop();
        double a = nums.pop();
        String op = opers.pop();
        switch(op) {
            case "+": nums.push(a+b); break;
            case "-": nums.push(a-b); break;
            case "*": nums.push(a*b); break;
            case "/": nums.push(a/b); break;
            default: break;
        }
    }

    public boolean isDouble(String s) {
        if (s.equals(".")) return true;
        for (int i = 0; i <= 9; i++) {
            if ((i + "").equals(s)) return true;
        }
        return false;
    }

    // simple CLI if run
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Calculator c = new Calculator();
        System.out.println("Enter expression to evaluate or 'quit':");
        while (true) {
            String line = in.nextLine();
            if (line==null) break;
            line = line.trim();
            if (line.equalsIgnoreCase("quit")) break;
            try {
                double val = c.evaluate(line);
                System.out.println(val);
            } catch(Exception e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}
