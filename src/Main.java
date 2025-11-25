import be.ehb.customers.Address;
import be.ehb.customers.Customer;
import be.ehb.customers.HomeCustomer;
import be.ehb.personen.Persoon;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        System.out.println("aantal personen " + Persoon.getAantalPersonen());
        Persoon p1 = new Persoon("Eddy", "Guerrero");
        Persoon p3 = new Persoon("Medhi", "Haitam");
        Persoon p2 = new Persoon("Sarah", "Garcia");
        System.out.println("aantal personen " + Persoon.getAantalPersonen());

        p2.setEmail("s.garcia@student.ehb.be");
        p2.setAdres(new Address("Nieuwstraat", "2", "Brussel", 1000));

        System.out.println(p1);
        System.out.println(p2);

    }
}