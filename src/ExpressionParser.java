import java.util.Scanner;

public class ExpressionParser {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an expression for evaluation "
         + "or type 'exit' to close the program: ");
        System.out.print("expr> ");

        while (true) {
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            } try {
                // Tokenize the input from user
                Tokenizer tokenizer = new Tokenizer(input);
                // Parse and evaluate the expression
                PrefixParser parser = new PrefixParser(tokenizer);
                int result = parser.parseExpression();

                System.out.println("Result: " + result);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
