import java.util.List;

public class Parser {
    private List<Token> tokens;
    private int current = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token consume(String type) throws Exception {
        Token token = peek();
        if (token.type.equals(type) || type.equals(token.value)) {
            current++;
            return token;
        } else {
            throw new Exception("Unexpected token: " + token);
        }
    }

    public Node parseExpr() throws Exception {
        Node node = parseTerm();
        while (peek().type.equals("OPERATOR") && (peek().value.equals("+") || peek().value.equals("-"))) {
            String op = consume("OPERATOR").value;
            Node right = parseTerm();
            node = new Node(op, node, right);
        }
        return node;
    }

    private Node parseTerm() throws Exception {
        Node node = parseFactor();
        while (peek().type.equals("OPERATOR") && (peek().value.equals("*") || peek().value.equals("/"))) {
            String op = consume("OPERATOR").value;
            Node right = parseFactor();
            node = new Node(op, node, right);
        }
        return node;
    }

    private Node parseFactor() throws Exception {
        Token token = peek();
        if (token.type.equals("NUMBER")) {
            consume("NUMBER");
            return new Node(token.value);
        } else if (token.value.equals("(")) {
            consume("(");
            Node node = parseExpr();
            consume(")");
            return node;
        } else {
            throw new Exception("Unexpected token in factor: " + token);
        }
    }
}
