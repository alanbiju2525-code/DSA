import java.util.Scanner;

public class BracketValidity {

    char[] stack;
    int top = -1;

    BracketValidity(int size) {
        stack = new char[size];
    }

    void push(char ch) {
        top++;
        stack[top] = ch;
    }

    char pop() {
        return stack[top--];
    }

    char peek() {
        return stack[top];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isMatching(char open, char close) {

        if (open == '(' && close == ')')
            return true;

        if (open == '[' && close == ']')
            return true;

        if (open == '{' && close == '}')
            return true;

        return false;
    }

    boolean isValid(String expression) {

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            // Opening bracket
            if (ch == '(' || ch == '[' || ch == '{') {

                push(ch);
            }

            // Closing bracket
            else if (ch == ')' || ch == ']' || ch == '}') {

                if (isEmpty()) {
                    return false;
                }

                char open = pop();

                if (!isMatching(open, ch)) {
                    return false;
                }
            }
        }

        return isEmpty();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expression = sc.nextLine();

        BracketValidity obj =
                new BracketValidity(expression.length());

        if (obj.isValid(expression)) {
            System.out.println("Valid");
        }
        else {
            System.out.println("Invalid");
        }
    }
}