public class StringBufferEx {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" World");
        // System.out.println(sb);

        sb.insert(5, " Beautiful");
        // System.out.println(sb);

        sb.replace(5, 15, " Gorgeous");
        // System.out.println(sb);

        sb.delete(5, 14);
        System.out.println(sb);

        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.charAt(6));

    }
}
