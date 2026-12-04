import java.util.Scanner;

public class EnhancedSwitchDemo5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Product ID to check the product label: ");
        int prodId = sc.nextInt();
        System.out.println(getResultViaYield(prodId));
    }

    private static String getResultViaYield(int id) {
        String res = switch (id) {
            case 001 -> "This id represents a smart tv";
            case 002 -> "This id represents a smart Phone";
            case 003, 004 -> "This id represents a smart microwave";
            default -> "Sorry, No match found";
        };
        return res;
    }
}
