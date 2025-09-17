import java.util.*;
import java.util.regex.*;

public class Lexer {
    private static final String numberPattern = "\\d+";
    private static final String operatorPattern = "[+\\-*/()]";
    private static final String whitespacePattern = "[ \t\r\n]+";

    public static List<Token> tokenize(String code) {
        List<Token> tokens = new ArrayList<>();
        String tokenPatterns = String.join("|",
                "(?<NUMBER>" + numberPattern + ")",
                "(?<OP>" + operatorPattern + ")",
                "(?<WS>" + whitespacePattern + ")"
        );

        Pattern pattern = Pattern.compile(tokenPatterns);
        Matcher matcher = pattern.matcher(code);

        while (matcher.find()) {
            if (matcher.group("NUMBER") != null) {
                tokens.add(new Token("NUMBER", matcher.group("NUMBER")));
            } else if (matcher.group("OP") != null) {
                tokens.add(new Token("OPERATOR", matcher.group("OP")));
            }
        }
        tokens.add(new Token("EOF", ""));
        return tokens;
    }
}
