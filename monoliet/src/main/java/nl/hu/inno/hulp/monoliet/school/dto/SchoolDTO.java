package nl.hu.inno.hulp.monoliet.school.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SchoolDTO(

        @NotNull
        String name,

        @NotNull
        String streetName,

        @NotNull
        int streetNumber,

        @NotNull
        String city,

        @NotNull
        String country,

        @NotNull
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
