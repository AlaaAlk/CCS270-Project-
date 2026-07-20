public class ExpressionConverter {
    public static String infixToPostfix(String expression){
        ArrayStack<Character> stack = new ArrayStack<>(expression.length());
        String postfix = "";

        for (int i = 0; i < expression.length(); i++){
            char ch = expression.charAt(i);
            if (ch == ' ')
                continue;
            if (isOperand(ch)){
                postfix += ch;
            }
            else if (ch == '('){
                stack.push(ch);
            }
            else if (ch == ')'){
                while (!stack.isEmpty() && stack.peek() != '('){
                    postfix += stack.pop();
                }
                stack.pop();
            }
            else if (isOperator(ch)){
                while (!stack.isEmpty() && stack.peek() != '(' && precedence(stack.peek()) >= precedence(ch)){
                    postfix += stack.pop();
                }
                stack.push(ch);
            }
        }
        while (!stack.isEmpty())
            postfix += stack.pop();

        return postfix;
    }

    public static boolean isOperator(char c){
        if (c == '+' || c == '-' || c == '*' || c == '/' || c == '^')
            return true;
        else return false;
    }

    public static boolean isOperand(char c){
        if (c >= '0' && c <= '9')
            return true;
        else return false;
    }

    public static int precedence(char operator){
        switch (operator){
            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

            case '^':
                return 3;

            default:
                return 0;
        }
    }
}
