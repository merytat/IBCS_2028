package Unit1.Recursion;

public class Recursive01 {
    static void main() {
        System.out.println(sum(6));
    }

    static int sum(int n){
        if (n == 1){ //base case
            return 1;
        }
        else{
            return n + sum(n-1); //general case
        }
    }

    static int sum2(int n){
        if (n > 0){ //general case
            return n + sum2(n-1);
        }

        return 0; //base case case

    }
}
