package Unit1;

public class testingRecursion {

    public static int m2(int n)
    {
        if (n == 1)
            return 25;
        else
            return m2(n+1);
    }

    static void main() {
        System.out.println(m2(5));
    }

}
