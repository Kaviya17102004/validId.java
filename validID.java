import java.util.Scanner;
public class validID {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the ID number: ");
        int n = sc.nextInt();
        if (isValidID(n)) {
            System.out.println("Valid ID");
        } else {
            System.out.println("Invalid ID");
        }
        sc.close();
    }
    // Function to check if ID is valid
    public static boolean isValidID(int n) {
        int squareN = n * n;                // N²
        int reverseN = reverseNumber(n);    // Reverse(N)
        int squareReverse = reverseN * reverseN; // (Reverse(N))²
        int reverseSquareReverse = reverseNumber(squareReverse); // Reverse((Reverse(N))²)

        return squareN == reverseSquareReverse; // Compare
    }
    // Function to reverse a number mathematically
    public static int reverseNumber(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }
}
