package algorithms.strings;

import java.util.regex.Pattern;

// Sample usage of regex
public class Regex {
    // Matches expressions with the format:
    // 1 to 1000 lowercase characters, one space, 1 to 4 digits, one space, 1 to 2000 lowercase characters
    private static boolean isValidExpression(String expression) {
        Pattern pattern = Pattern.compile("([a-z]{1,1000}) (\\d{1,4}) ([a-z]{1,2000})");
        return pattern.matcher(expression).matches();
    }
}
