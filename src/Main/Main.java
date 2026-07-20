import java.util.Random;

public class Main {
    public static String[] generateExpressions() {
        Random rand = new Random();
        String[] expressions = new String[100];
        char[] operators = {'+', '-', '*', '/', '^'};

        int index = 0;

        for (int group = 0; group < 100; group++) {

            int operands = group + 2;
            int operatorsNeeded = operands - 1;
            StringBuilder expr = new StringBuilder();

            for (int i = 0; i < operatorsNeeded; i++) {
                expr.append(rand.nextInt(9) + 1);
                expr.append(operators[rand.nextInt(4)]);
            }

            expr.append(rand.nextInt(9) + 1);

            expressions[index++] = expr.toString();
        }

        return expressions;
    }

    public static void main(String[] args) {
        String[] expressions = generateExpressions();

        System.out.println("===== Expression Evaluation Comparison =====\n");
        int trial = 1;

        // to warm up the JVM
        for (int i = 0; i < 10000; i++) {
            ExpressionConverter.infixToPostfix("2+3*4");
            ExpressionEvaluator.evaluatePostfix("234*+");
            ExpressionEvaluator.evaluateInfix("2+3*4");
        }

        for (String infix : expressions) {
            int n = infix.replace(" ", "").length();

            long totalTime1 = 0;
            long totalTime2 = 0;

            String postfix = "";
            int answer1 = 0;
            int answer2 = 0;

            // warmup
            ExpressionConverter.infixToPostfix(infix);
            ExpressionEvaluator.evaluatePostfix(
                    ExpressionConverter.infixToPostfix(infix));
            ExpressionEvaluator.evaluateInfix(infix);

            for (int i = 0; i < 1000; i++) {

                // Algo 1
                long start1 = System.nanoTime();

                postfix = ExpressionConverter.infixToPostfix(infix);
                answer1 = ExpressionEvaluator.evaluatePostfix(postfix);

                long end1 = System.nanoTime();
                totalTime1 += end1 - start1;

                // Algo 2
                long start2 = System.nanoTime();

                answer2 = ExpressionEvaluator.evaluateInfix(infix);

                long end2 = System.nanoTime();
                totalTime2 += end2 - start2;
            }

            double avg1 = totalTime1 / 1000.0 / 1000.0; // ms
            double avg2 = totalTime2 / 1000.0 / 1000.0; // ms

            System.out.println("----------------------------------------");
            System.out.println("Trial: " + trial);
            System.out.println("Infix: " + infix);
            System.out.println("Expression length: " + n);

            System.out.println("\nAlgorithm 1");
            System.out.println("Postfix: " + postfix);
            System.out.println("Answer: " + answer1);
            System.out.printf("Average Time: %.3f ms%n", avg1);

            System.out.println("\nAlgorithm 2");
            System.out.println("Answer: " + answer2);
            System.out.printf("Average Time: %.3f ms%n", avg2);

            System.out.printf("%nDifference: %.3f ms%n", avg1 - avg2);

            trial++;
        }

        System.out.println("================================");


    }
}