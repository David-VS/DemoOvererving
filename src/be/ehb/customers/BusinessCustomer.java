package be.ehb.customers;

public class BusinessCustomer extends Customer{

    private long VATnr;

    public BusinessCustomer(int ID, String naam, long VATnr) {
        super(ID, naam);//neem dit van de klasse waar we van overerven
        this.VATnr = VATnr;
    }


}
