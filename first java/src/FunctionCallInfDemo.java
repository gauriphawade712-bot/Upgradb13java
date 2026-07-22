public class FunctionCallInfDemo {
    public static void main(String[] args){
        system.out.println("I am in Main");
        brazil();
        system.out.println("I am finally back in Main");
    }
    public static void brazil()
    {
        system.out.println("I am in Brazil");
        france();
        system.out.println("I am back in Brazil");

    }
    public static void france()
    {

        system.out.println("I am in france");
    }
}
