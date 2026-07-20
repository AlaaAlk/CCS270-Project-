public class ExpressionEvaluator{
    public static int evaluatePostfix(String postfix){
        ArrayStack<Integer> stack = new ArrayStack<>(postfix.length());

        for (int i = 0; i < postfix.length(); i++){
            char ch = postfix.charAt(i);
            int number = ch - '0'; //to convert from char to int

            if (ch == ' ')
                continue;
            if (ExpressionConverter.isOperand(ch)){
                stack.push(number);
            }
            else if (ExpressionConverter.isOperator(ch)){
                int right = stack.pop();
                int left = stack.pop();
                int result = applyOperation(left, right, ch);
                stack.push(result);
            }
        }
        return stack.pop();
    }

    public static int evaluateInfix(String infix){
        ArrayStack<Integer> valStack = new ArrayStack<>(infix.length());
        ArrayStack<Character> opStack = new ArrayStack<>(infix.length());

        for (int i = 0; i < infix.length(); i++){
            char ch = infix.charAt(i);

            if (ch == ' ')
                continue;
            if (ExpressionConverter.isOperand(ch))
                valStack.push(ch - '0');
            else if (ch == '(')
                opStack.push(ch);
            else if (ch == ')'){
                while (!opStack.isEmpty() && opStack.peek() != '('){
                    int right = valStack.pop();
                    int left = valStack.pop();
                    char op = opStack.pop();
                    valStack.push(applyOperation(left, right, op));
                }
                opStack.pop();
            }
            else if (ExpressionConverter.isOperator(ch)){
                while (!opStack.isEmpty() && opStack.peek() != '(' && ExpressionConverter.precedence(opStack.peek()) >= ExpressionConverter.precedence(ch)){
                    int right = valStack.pop();
                    int left = valStack.pop();
                    char op = opStack.pop();
                    valStack.push(applyOperation(left, right, op));
                }
                opStack.push(ch);
            }
        }
        while (!opStack.isEmpty()){
            int right = valStack.pop();
            int left = valStack.pop();
            char op = opStack.pop();
            valStack.push(applyOperation(left, right, op));
        }
        return valStack.pop();
    }

    public static int applyOperation(int left, int right, char ch){
        switch (ch){
            case '+':
                return left + right;
            case '-':
                return left - right;
            case '*':
                return left * right;
            case '/':
                return left / right;
            case '^':
                return (int) Math.pow(left, right);
            default:
                return 0;
        }
    }
}