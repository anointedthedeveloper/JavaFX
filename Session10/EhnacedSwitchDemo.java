import java.util.Scanner;
public class EnhancedSwitchDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Prodcut ID to check the Product label:");
		int prodID = sc.nextInt();
		switch (prodID) {
			case 101, 102, 103 : 
			System.out.println("You have selected a smartwatch!");
			break;
			case 104,105:
			System.out.println("You have selected a smartphone!");
			break;
		}
	}
}