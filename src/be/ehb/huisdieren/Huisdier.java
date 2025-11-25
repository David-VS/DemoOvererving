package be.ehb.huisdieren;

/*TODO create class Pet
        * Maak een Huisdier, huisdieren hebben een gewicht, leeftijd en naam.
        * Zorg voor een constructor, getters, setters en een toString functie.
        */

public abstract class Huisdier {

    public double gewicht;
    public double leeftijd;
    public String naam;

    public Huisdier(double gewicht, double leeftijd, String naam) {
        this.gewicht = gewicht;
        this.leeftijd = leeftijd;
        this.naam = naam;
    }

    public double getGewicht() {
        return gewicht;
    }

    public void setGewicht(double gewicht) {
        this.gewicht = gewicht;
    }

    public double getLeeftijd() {
        return leeftijd;
    }

    public void setLeeftijd(double leeftijd) {
        this.leeftijd = leeftijd;
    }

    public String getNaam() {
        return naam;
    }

    public void setNaam(String naam) {
        this.naam = naam;
    }

    public abstract void maakGeluid();

    @Override
    public String toString() {
        return "Huisdier{" +
                "gewicht=" + gewicht +
                ", leeftijd=" + leeftijd +
                ", naam='" + naam + '\'' +
                '}';
    }
}
