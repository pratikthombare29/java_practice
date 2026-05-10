import java.util.*;

public class PassThePillow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        System.out.println("Enter t:");
        int t = sc.nextInt();

        int cycle = 2 * (n - 1);
        int pos = t % cycle;

        if (pos < n) {
            System.out.println(pos + 1);
        } else {
            System.out.println(n - (pos - (n - 1)));
        }
    }
}