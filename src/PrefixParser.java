// Parser evaluates an expression using recursive methods
public class PrefixParser {
    private Tokenizer tokenizer;
    private Token currentToken;

    PrefixParser(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
        this.currentToken = tokenizer.nextToken();
    }

    // Consume the current token if it matches expected type
    private void eat(TokenType expected) {
        if (currentToken.type == expected) {
            currentToken = tokenizer.nextToken();
        } else {
            throw new RuntimeException("Expected " + expected + " but got " + currentToken.type);
        }
    }

    // Parse expressions token by token, and correctly identify numbers vs other chars
    int parseExpression() {
        if (currentToken.type == TokenType.NUMBER) {
            int value = Integer.parseInt(currentToken.text);
            eat(TokenType.NUMBER);
            return value;
        }


        TokenType op = currentToken.type;

        if (op == TokenType.PLUS ||
                op == TokenType.MINUS ||
                op == TokenType.MULT ||
                op == TokenType.DIV) {

            eat(op);

            int left = parseExpression();
            int right = parseExpression();

            int plus = left + right;
            int minus = left - right;
            int multiply = left * right;
            int div = left / right;

            switch (op) {
                case PLUS:
                    return plus;
                case MINUS:
                    return minus;
                case MULT:
                    return multiply;
                case DIV:
                    return div;
            }
        }
        throw new RuntimeException("Expected " + op + " but got " + currentToken.type);
    }
}
