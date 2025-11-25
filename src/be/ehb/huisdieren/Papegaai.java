package be.ehb.huisdieren;

import be.ehb.huisdieren.gedrag.KanLopen;
import be.ehb.huisdieren.gedrag.KanVliegen;

public class Papegaai extends Huisdier implements KanVliegen, KanLopen {

    public Papegaai(double gewicht, double leeftijd, String naam) {
        super(gewicht, leeftijd, naam);
    }

    @Override
    public void maakGeluid() {
        System.out.println("Araaa");
    }

    @Override
    public String toString() {
        return "Papegaai{" +
                "gewicht=" + gewicht +
                ", leeftijd=" + leeftijd +
                ", naam='" + naam + '\'' +
                '}';
    }
}
