package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import org.springframework.beans.factory.annotation.Value;

@Embeddable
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

    public void updateAdress(String streetName, Integer streetNumber, String city, String country, String postcode) {
        if (streetName != null) this.streetName = streetName;
        if (streetNumber != null) this.streetNumber = streetNumber;
        if (city != null) this.city = city;
        if (country != null) this.country = country;
        if (postcode != null) this.postcode = postcode;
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
}
