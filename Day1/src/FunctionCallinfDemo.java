public class FunctionCallinfDemo {
    public FunctionCallinfDemo() {
    }

    public static void main(String[] args) {
        System.out.println("I am in Main");
        brazil();
        System.out.println("I am finally back in Main");
    }

    public static void brazil() {
        System.out.println("I am in Brazil");
        france();
        System.out.println("I am back in Brazil");
    }

    public static void france() {
        System.out.println("I am in France");
    }
}
