class Token {

    TokenType type;
    String text;

    // Constructor method to initialize each token in expression
    Token(TokenType type, String text) {
        this.type = type;
        this.text = text;
    }
}
