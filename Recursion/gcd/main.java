package DSA2.Recursion.gcd;

public class main {

    static int gcd (int M, int N) {
        return (N==0)? M : gcd (N, M%N);
    }

    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        System.out.println(gcd(a, b));
    }
    
}
