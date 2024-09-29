package nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record SchoolDTO(

        @NotBlank
        String name,

        @NotBlank
        String streetName,

        @NotNull
        int streetNumber,

        @NotBlank
        String city,

        @NotBlank
        String country,

        @NotBlank
        String postcode

) {
    public SchoolDTO(String name, String streetName, int streetNumber, String city, String country, String postcode) {
        this.name = name;
        this.streetName = streetName;
        this.streetNumber = streetNumber;
        this.city = city;
        this.country = country;
        this.postcode = postcode;
    }
}
