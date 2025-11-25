package be.ehb.huisdieren;

public class Kat extends Huisdier{

    public Kat(double gewicht, double leeftijd, String naam) {
        super(gewicht, leeftijd, naam);
    }

    @Override
    public void maakGeluid() {
        System.out.println("Miauw");
    }

    @Override
    public String toString() {
        return "Kat{" +
                "gewicht=" + gewicht +
                ", leeftijd=" + leeftijd +
                ", naam='" + naam + '\'' +
                '}';
    }
}
