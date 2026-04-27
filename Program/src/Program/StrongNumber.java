package Program;

public class StrongNumber {
    static int fact(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        return f;
    }

    public static void main(String[] args) {
        int num = 145, temp = num, sum = 0;

        while (num != 0) {
            sum += fact(num % 10);
            num /= 10;
        }

        System.out.println(temp == sum ? "Strong Number" : "Not Strong");
    }
}