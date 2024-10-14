package nl.hu.inno.hulp.domain;

import java.util.Objects;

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
    }
    protected Adress() {
    }

    public String getStreetName() {
        return streetName;
    }

    public int getStreetNumber() {
        return streetNumber;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getPostcode() {
        return postcode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Adress adress = (Adress) o;
        return streetNumber == adress.streetNumber && Objects.equals(streetName, adress.streetName) && Objects.equals(city, adress.city) && Objects.equals(country, adress.country) && Objects.equals(postcode, adress.postcode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(streetName, streetNumber, city, country, postcode);
    }
}
