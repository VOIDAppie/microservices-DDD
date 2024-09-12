package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren;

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


}
