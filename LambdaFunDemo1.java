interface Message {
    void show();
}

public class LambdaFunDemo1 {
    public static void main(String[] args) {
        Message msg = () -> {
            System.out.println("Hello Java");
        };

        msg.show();
    }

}
