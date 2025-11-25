import be.ehb.DoosGegevens;
import be.ehb.customers.Address;
import be.ehb.customers.Customer;
import be.ehb.customers.HomeCustomer;
import be.ehb.huisdieren.Hond;
import be.ehb.huisdieren.Huisdier;
import be.ehb.huisdieren.Kat;
import be.ehb.personen.Persoon;
import be.ehb.zwembad.Zwembad;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] namen = {"Zakaria", "Jos", "Nuria", "Ng", "Albert"};
        System.out.println(Arrays.toString(namen));
        Arrays.sort(namen);
        System.out.println(Arrays.toString(namen));

        DoosGegevens[] dozenGegevens = {new DoosGegevens(10),
                new DoosGegevens(4),
                new DoosGegevens(6)};
        System.out.println(Arrays.toString(dozenGegevens));
        Arrays.sort(dozenGegevens);
        System.out.println(Arrays.toString(dozenGegevens));

        Hond h = new Hond(10, 3, "Milouke", 123456);
        Kat k = new Kat(2, 8, "Minoes");

        //if x(A) works and A -> B, then x(B)
        Huisdier[] dieren = {h, k};
        for (Huisdier dier : dieren){
            dier.maakGeluid();
        }

        /*
        System.out.println("aantal personen " + Persoon.getAantalPersonen());
        Persoon p1 = new Persoon("Eddy", "Guerrero");
        Persoon p3 = new Persoon("Medhi", "Haitam");
        Persoon p2 = new Persoon("Sarah", "Garcia");
        System.out.println("aantal personen " + Persoon.getAantalPersonen());

        p2.setEmail("s.garcia@student.ehb.be");
        p2.setAdres(new Address("Nieuwstraat", "2", "Brussel", 1000));

        System.out.println(p1);
        System.out.println(p2);

        /*
        Zwembad z = new Zwembad(2.5, 1,80.75, 45 );
        System.out.println("De totale kost van het zwembad " + z.totaalPrijs());
        */
    }
}