package weather;

public class NotifierFactory {
    public static Notifier create(String weatherConditions) {
        if (weatherConditions.equals("rainy")) {
            return new Phone();
        } else if (weatherConditions.equals("sunny")) {
            return new Email();
        }
        return null;
    }
}
