package weather;

public class WeatherTracker {
    String currentConditions;
    Phone phone;
    Email email;

    public WeatherTracker() {
        phone = new Phone();
        email = new Email();
    }

    public void setCurrentConditions(String weatherDescription) {
        this.currentConditions = weatherDescription;
        Notifier notifier = NotifierFactory.create(weatherDescription);
        if (notifier != null) {
            String alert = notifier.generateWeatherAlert(weatherDescription);
            System.out.print(alert);
        }
    }
}