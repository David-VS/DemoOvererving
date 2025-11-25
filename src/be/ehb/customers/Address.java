package be.ehb.customers;

public class Address {

    private String street, nr, city;
    private int zipCode;

    public Address(String street, String nr, String city, int zipCode) {
        this.street = street;
        this.nr = nr;
        this.city = city;
        this.zipCode = zipCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getNr() {
        return nr;
    }

    public void setNr(String nr) {
        this.nr = nr;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getZipCode() {
        return zipCode;
    }

    public void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }

    //best overschrijven uit klasse Object
    //anders moeilijk leesbaar als mens
    @Override
    public String toString() {
        return "Address{" +
                "street='" + street + '\'' +
                ", nr='" + nr + '\'' +
                ", city='" + city + '\'' +
                ", zipCode=" + zipCode +
                '}';


    }



}
