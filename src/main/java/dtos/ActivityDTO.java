package dtos;

import enums.ExerciseType;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Builder
@AllArgsConstructor
public class ActivityDTO {
    private LocalDateTime exerciseDate;
    private ExerciseType exerciseType;
    private LocalTime exerciseTime;
    private LocalTime duration; // seconds
    private int distance; // meters
    private String comment;
    CityInfoDTO cityInfoDTO;
    WeatherDTO weatherDTO;
}
