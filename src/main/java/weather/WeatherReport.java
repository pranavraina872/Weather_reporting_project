package weather;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class WeatherReport {
    private static final String APP_NAME = "Weather";
    private static final String APP_VERSION = "1.0";
    private static final String API_KEY = "e9badbbd2d27037e811b4500b1dbfcd0";

    public String getWeatherData(String city, String state, String country) {
        try {
            String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" + city.trim() + "," + state.trim() + "," + country.trim() + "&appid=" + API_KEY + "&units=metric";
            URL url = new URL(apiUrl);
            HttpURLConnection
                    connection = (HttpURLConnection)
                    url.openConnection();
            connection.setRequestMethod("GET");
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();
            JSONObject jsonObject = new JSONObject(response.toString());
            JSONObject main = jsonObject.getJSONObject("main");
            Double temp = main.getDouble("temp");
            int humidity = main.getInt("humidity");
            JSONObject wind = jsonObject.getJSONObject("wind");
            Double windSpeed = wind.getDouble("speed");

            String desc = jsonObject.getJSONArray("weather").getJSONObject(0).getString("description");
            return "\n---" + city.toUpperCase() + "---" + "\nTemp: " + temp + "\u00B0C" + "\nHumidity: " + humidity + "%"  + "\nWindSpeed:" + windSpeed + "m/s" + "\nStatus:"+ desc.toUpperCase();
        } catch (Exception e) {
            e.printStackTrace();
            return "error fetching weather data.";
        }
    }
}
