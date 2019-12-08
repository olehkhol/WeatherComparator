package ua.in.khol.oleh.touristweathercomparer.model.weather.accu;

public class AccuAuth {
    private static final String SECRET_KEY = "YOUR_API_KEY";

    public static String getSecretKey() {
        return SECRET_KEY;
    }
}
