import Services.CityServices;
import Services.WeatherServices;
import dtos.ActivityDTO;
import dtos.CityInfoDTO;
import dtos.WeatherDTO;
import enums.ExerciseType;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Activitylogger output >>>>>");

        WeatherServices weatherServices = new WeatherServices();

        WeatherDTO weatherDTO = weatherServices.getWeatherInfo("Kongens+Lyngby");
        System.out.println(weatherDTO);

        CityServices cityServices = new CityServices();
        CityInfoDTO[] cityInfoDTOS = cityServices.getCityInfo("Kongens+Lyngby");
        Arrays.asList(cityInfoDTOS).forEach(System.out::println);

        ActivityDTO activityDTO = ActivityDTO.builder()
                .cityInfoDTO(cityInfoDTOS[0])
                .weatherDTO(weatherDTO)
                .distance(5000)
                .exerciseDate(LocalDateTime.now())
                .duration(LocalTime.of(0,25,30))
                .exerciseType(ExerciseType.JOGGING)
                .comment("Fin tur")
                .build();
    }
}
