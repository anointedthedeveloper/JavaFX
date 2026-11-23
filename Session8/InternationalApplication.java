package Session8;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class InternationalApplication {

    static public void printValue(Locale currentLocale) {
        Integer value = new Integer(123456);
        Double amt = new Double(345987.246);
        NumberFormat numFormatObj = NumberFormat.getNumberInstance(currentLocale);
        System.out.println(numFormatObj.format(value) + " " + currentLocale.toString());
        System.out.println(numFormatObj.format(amt) + " " + currentLocale.toString());
    }

    public static void main(String[] args) {
        String language, country;
        if (args.length != 2) {
            language = "en";
            country = "US";
        } else {
            language = args[0];
            country = args[1];
        }

        Locale currentLocale = new Locale(language, country);
        ResourceBundle messages = ResourceBundle.getBundle("MessagesBundle", currentLocale);

        System.out.println(messages.getString("greetings"));
        System.out.println(messages.getString("inquiry"));
        System.out.println(messages.getString("farewell"));

        printValue(currentLocale);
    }
}
