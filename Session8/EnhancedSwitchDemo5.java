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
            case 1 -> "This id represents a smart tv";
            case 2 -> "This id represents a smart Phone";
            case 3, 4 -> "This id represents a smart microwave";
            default -> "Sorry, No match found";
        };
        return res;
    }
}
