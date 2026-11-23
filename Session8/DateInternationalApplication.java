package Session8;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

public class DateInternationalApplication {
    public static void main(String[] args) {
        Locale locale = new Locale("ja", "JP");
        DateFormat dateFormatter = DateFormat.getDateInstance(DateFormat.MEDIUM, locale);
        Date today = new Date();
        System.out.println(dateFormatter.format(today));
    }
}
