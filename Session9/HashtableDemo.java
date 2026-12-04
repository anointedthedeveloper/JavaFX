package Session9;
import java.util.Hashtable;
public class HashtableDemo {
    public static void main(String[] args) {
        Hashtable<String, String> countries = new Hashtable<>();
        countries.put("Nigeria", "Abuja");
        countries.put("Ghana", "Accra");
        countries.put("England", "London");
        countries.put("France", "Paris");
        String capital = countries.get("Nigeria");
        System.out.println("Capital of Nigeria: " + capital);
    }
}
