package Session8;

import java.text.MessageFormat;
import java.util.Date;
import java.util.Locale;
import java.util.ResourceBundle;

public class MessageFormatterInternationalApplication {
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
        MessageFormat formatter = new MessageFormat("");
        formatter.setLocale(currentLocale);

        ResourceBundle messages = ResourceBundle.getBundle("MessageFormatBundle", currentLocale);
        Object[] messageArguments = { messages.getString("disk"), new Integer(7), new Date() };

        formatter.applyPattern(messages.getString("template"));
        System.out.println(formatter.format(messageArguments));
    }
}
