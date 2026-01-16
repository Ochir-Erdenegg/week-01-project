import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ehnii too awh:");
        double a = scanner.nextDouble();

        System.out.println("2 dah too awna u:");
        double b = scanner.nextDouble();

        System.out.println("Uildel awh temdegt (+, -, *, /):");
        char c = scanner.next().charAt(0);

        double result = 0; // үр дүн хадгалах хувьсагч
        boolean error = false;

        // Үйлдлүүд
        if (c == '+') {
            result = a + b;
        } else if (c == '-') {
            result = a - b;
        } else if (c == '*') {
            result = a * b;
        } else if (c == '/') {
            if (b == 0) {
                System.out.println("Алдаа: 0-оор хувааж болохгүй!");
                error = true;
            } else {
                result = a / b;
            }
        } else {
            System.out.println("Алдаа: Буруу үйлдэл оруулсан байна!");
            error = true;
        }

        // Үр дүнг хэвлэх
        if (!error) {
            System.out.println("\n=== Үр дүн ===");
            System.out.println(a + " " + c + " " + b + " = " + result);
        }

        scanner.close();
    }
}


