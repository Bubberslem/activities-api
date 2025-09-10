package Services;

import com.fasterxml.jackson.databind.ObjectMapper;
import dtos.CityInfoDTO;
import dtos.WeatherDTO;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CityServices {

    public CityInfoDTO[] getCityInfo(String city) {
        CityInfoDTO[] cityInfoDTO = null;
        ObjectMapper objectMapper = new ObjectMapper();

        HttpClient httpClient = HttpClient.newHttpClient();

        try{
            // Create a request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://dawa.aws.dk/steder?hovedtype=Bebyggelse&undertype=by&prim%C3%A6rtnavn=" + city))
                    .GET()
                    .build();

            // Send request (get weather data)
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // Check if the request went well
            if(response.statusCode() == 200){
                String json = response.body();
                cityInfoDTO = objectMapper.readValue(json, CityInfoDTO[].class);
                // Print out JSON result
                //System.out.println(json);
            }else {
                System.out.println("Fejl ved læsning af by-API");
                System.out.println("Fejl: "+ response.statusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cityInfoDTO;
    }
}
