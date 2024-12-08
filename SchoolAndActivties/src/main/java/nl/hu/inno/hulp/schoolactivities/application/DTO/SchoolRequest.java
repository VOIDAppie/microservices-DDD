package nl.hu.inno.hulp.schoolactivities.application.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SchoolRequest(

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
    public SchoolRequest(String name, String streetName, int streetNumber, String city, String country, String postcode) {
        this.name = name;
        this.streetName = streetName;
        this.streetNumber = streetNumber;
        this.city = city;
        this.country = country;
        this.postcode = postcode;
    }
}
