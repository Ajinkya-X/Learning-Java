import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexEx1 {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("//d+");

        Matcher matcher = pattern.matcher("12345");

        if (matcher.matches()) {
            System.out.println("Match found");
        } else {
            System.out.println("Match not found");
        }

    }

}
