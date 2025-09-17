import java.util.List;
import java.util.Scanner;

public class MiniCompilerWithTree {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an arithmetic expression:");
        String expression = scanner.nextLine();

        // Tokenize input
        List<Token> tokens = Lexer.tokenize(expression);

        System.out.println("\nTokens:");
        for (Token token : tokens) {
            System.out.println(token);
        }

        // Parse tokens into a parse tree
        Parser parser = new Parser(tokens);
        Node root = parser.parseExpr();

        System.out.println("\nParse Tree:");
        TreePrinter.print(root, "", false);

        // Evaluate the expression
        int result = Evaluator.evaluate(root);
        System.out.println("\nEvaluated Result: " + result);

        scanner.close();
    }
}
