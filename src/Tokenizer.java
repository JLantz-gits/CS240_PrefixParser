// Convert raw text input into tokens for evaluation
public class Tokenizer {

    private String input;
    private int pos = 0;

    Tokenizer(String input) {
        this.input = input;
    }

    // Method to remove all whitespace from input, for simplicity.
    public void skipWhitespace() {
        while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) { pos++; }
    }

    // Method to produce the next token from the input string
    Token nextToken() {
        skipWhitespace();
        if (pos >= input.length()) {
            return new Token(TokenType.EOF, "");
        }

        // Read current token in expression
        char current = input.charAt(pos);

        // Improved logic from professor, proper parsing logic for each token
        if (Character.isDigit(current) || input.charAt(pos + 1) != ' ') {
            int start = pos;
            while (pos < input.length() && Character.isDigit(input.charAt(pos))) pos++;
            return (new Token(TokenType.NUMBER, input.substring(start, pos)));
        }

        // Allows program to recognize mathematical operators
        switch (current) {
            case '+':
                pos++; return new Token(TokenType.PLUS, "+");
            case '-':
                pos++; return new Token(TokenType.MINUS, "-");
            case '*':
                pos++; return new Token(TokenType.MULT, "*");
            case '/':
                pos++; return new Token(TokenType.DIV, "/");
            default:
                throw new RuntimeException("Invalid token: " + current);
        }
    }
}
