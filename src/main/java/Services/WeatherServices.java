package Services;

import com.fasterxml.jackson.databind.ObjectMapper;
import dtos.WeatherDTO;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherServices {

    public WeatherDTO getWeatherInfo(String city) {
        WeatherDTO weatherDTO = null;
        ObjectMapper objectMapper = new ObjectMapper();

        HttpClient httpClient = HttpClient.newHttpClient();

        try{
            // Create a request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://vejr.eu/api.php?location=" + city + "&degree=C"))
                    .GET()
                    .build();

            // Send request (get weather data)
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // Check if the request went well
            if(response.statusCode() == 200){
                String json = response.body();
                weatherDTO = objectMapper.readValue(json, WeatherDTO.class);
                // Print out JSON result
                //System.out.println(json);
            }else {
                System.out.println("Fejl ved læsning af vejr-API");
                System.out.println("Fejl: "+ response.statusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return weatherDTO;
    }
}
