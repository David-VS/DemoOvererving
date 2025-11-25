package be.ehb.customers;

public class HomeCustomer extends Customer{
    //wat maakt een particulier speciaal?
    private boolean subscribedToNewsletter;

    public HomeCustomer(int ID, String naam, boolean subscribedToNewsletter) {
        super(ID, naam);
        this.subscribedToNewsletter = subscribedToNewsletter;
    }

    @Override
    public String toString() {
        return super.toString() +
                "subscribedToNewsletter=" + subscribedToNewsletter ;
    }
}
