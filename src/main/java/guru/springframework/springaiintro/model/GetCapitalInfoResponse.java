package guru.springframework.springaiintro.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record GetCapitalInfoResponse(@JsonPropertyDescription("This is the city name") String cityName,
                                     @JsonPropertyDescription("This is the city population") String population,
                                     @JsonPropertyDescription("This is the region in which the city is located") String region,
                                     @JsonPropertyDescription("This is the official language used in the city") String language,
                                     @JsonPropertyDescription("This is the official currency used in the city") String currency) {
}
