import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        //int b = in.nextInt();
        // 1 + 2 + 3 + ... + 100 = 5050
        int sum = 1;
        System.out.print("1");
        for(int i=2; i<=n; i++) {
            System.out.print("+" + i);
            sum = sum + i;
        }
        System.out.println("=" + sum);
    }
}