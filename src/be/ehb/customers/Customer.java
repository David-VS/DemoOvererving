package be.ehb.customers;

public class Customer {
    //eigenschappen
    private int ID;
    private String naam;
    private Address billingAddress;

    //actions
    //maak een klant
    public Customer(int ID, String naam) {
        this.ID = ID;
        this.naam = naam;
    }

    //id opvragen
    public int getID() {
        return ID;
    }

    //naam opvragen en aanpassen
    public String getNaam() {
        return naam;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    //address toevoegen en aanpassen
    public Address getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(Address billingAddress) {
        this.billingAddress = billingAddress;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "ID=" + ID +
                ", naam='" + naam + '\'' +
                ", billingAddress=" + billingAddress +
                '}';
    }

    //hiermee bepalen hoe we twee klanten vergelijken
    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Customer customer)) return false;
        return ID == customer.ID;
    }

    @Override
    public int hashCode() {
        return ID;
    }
}
