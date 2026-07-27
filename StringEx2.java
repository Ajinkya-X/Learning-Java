import java.util.StringTokenizer;;

public class StringEx2 {
    public static void main(String[] args) {

        // String str = "Java C C++ Python CSS";
        // StringTokenizer st = new StringTokenizer(str);

        String str = "Java, C, C++, Python, CSS";
        StringTokenizer st = new StringTokenizer(str, ",");

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken().trim());

        }
    }
}
