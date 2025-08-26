import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a, b, r;
        int op;

        a = sc.nextDouble();
        op = sc.nextInt();
        b = sc.nextDouble();

        if (op == 1) r = a + b;
        else if (op == 2) r = a - b;
        else if (op == 3) r = a * b;
        else r = a / b;

        System.out.println(r);
    }
}
