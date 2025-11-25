package be.ehb.huisdieren;

/*
TODO create class Dog
        Maak vervolgens een klasse hond die hier van gaat overerven.
        * Honden nemen alles over van een Huisdier en voegen nog een stamboeknummer toe.
        * Voorzie ook hiervoor een constructor, getters, setters en een toString functie.
        *
 */

import be.ehb.huisdieren.gedrag.KanLopen;
import be.ehb.huisdieren.gedrag.KanZwemmen;

public class Hond extends Huisdier implements KanLopen, KanZwemmen {

    public int stamboekNR;

    public Hond(double gewicht, double leeftijd, String naam, int stamboekNR) {
        super(gewicht, leeftijd, naam);
        this.stamboekNR = stamboekNR;
    }

    public int getStamboekNR() {
        return stamboekNR;
    }

    @Override
    public void maakGeluid() {
        System.out.println("Waf waf");
    }

    @Override
    public String toString() {
        return "Hond{" +
                "stamboekNR=" + this.stamboekNR +
                ", gewicht=" + super.gewicht +
                ", leeftijd=" + super.leeftijd +
                ", naam='" + super.naam + '\'' +
                '}';
    }
}
