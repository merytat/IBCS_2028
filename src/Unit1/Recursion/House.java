package Unit1.Recursion;

public class House {

    public static void roof(){
        System.out.println("   /   \\ ");
        System.out.println("  /     \\");
        System.out.println(" /       \\");
        System.out.println("/_________\\");
    }

    public static String path(){
        String result = "   ** \n   ********";
        return result;
    }

    public static String base(String address) {
        String result = " | " + address + "  |  \n" +
                " |       | \n |________| ";
        return result;
    }

    static void main() {
        roof();
        System.out.println(base("G123"));
        System.out.println(path());
    }
}
