package com.darkm.lox;

class Token {
    final TokenType type;
    final String lexeme;
    final int line;
    final Object literal;

    public Token(TokenType type, String lexeme, int line, Object literal) {
        this.type = type;
        this.lexeme = lexeme;
        this.line = line;
        this.literal = literal;
    }

    public String toString() {
        return type + " " + lexeme + " " + literal;
    }


}
