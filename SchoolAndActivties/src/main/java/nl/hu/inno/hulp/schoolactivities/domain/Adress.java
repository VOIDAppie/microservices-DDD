package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.Embeddable;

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

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public int getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(int streetNumber) {
        this.streetNumber = streetNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }
}
