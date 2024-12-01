package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.Embeddable;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

//@Embeddable
@Document
public class Adress {
    private String streetName;
    private int streetNumber;
    private String city;
    private String country;
    private String postcode;

    public Adress(String streetName, int streetNumber, String city, String country, String postcode) {
        this.streetName = streetName;
        this.streetNumber = streetNumber;
        this.city = city;
        this.country = country;
        this.postcode = postcode;

        this.validate();
    }

    protected Adress() {

    }

    private void validate() {
        if (streetName == null || streetName.isEmpty()) {
            throw new IllegalArgumentException("Street name cannot be null or empty");
        }
        if (city == null || city.isEmpty()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        if (country == null || country.isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }
        if (postcode == null || postcode.isEmpty()) {
            throw new IllegalArgumentException("Postcode cannot be null or empty");
        }
    }

    public Adress newAdress(String streetName, Integer streetNumber, String city, String country, String postcode)
    {
        return new Adress(streetName, streetNumber, city, country, postcode);
    }

    public String getStreetName() {
        return streetName;
    }
    public int getStreetNumber() {return streetNumber;}
    public String getCity() {
        return city;
    }
    public String getCountry() {
        return country;
    }
    public String getPostcode() {return postcode;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Adress adress = (Adress) o;
        return streetNumber == adress.streetNumber && streetName.equals(adress.streetName) && city.equals(adress.city) && country.equals(adress.country) && postcode.equals(adress.postcode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(streetName, streetNumber, city, country, postcode);
    }
}
