package be.ehb.huisdieren;

import be.ehb.huisdieren.gedrag.KanZwemmen;

public class Schildpad extends Huisdier implements KanZwemmen {

    public Schildpad(double gewicht, double leeftijd, String naam) {
        super(gewicht, leeftijd, naam);
    }

    @Override
    public void maakGeluid() {
        System.out.println("blub blub");
    }

    @Override
    public String toString() {
        return "Schildpad{" +
                "gewicht=" + gewicht +
                ", leeftijd=" + leeftijd +
                ", naam='" + naam + '\'' +
                '}';
    }
}
