package be.ehb.zwembad;
/*
gegevens nodig:

de straal van het zwembad zelf
de breedte van het pad
de prijs voor het pad, we gaan er van uit dat dit een prijs per vierkante meter is, bv. 45 €/m²
de prijs voor de omheining, we gaan er van uit dat dit een prijs is per meter, bv. 80.75 €/m
Binnen deze klasse schrijf je functies uit om het volgende te berekenen:

De prijs van het pad
De prijs van de omheining
De totale prijs hiervoor
*/
public class Zwembad {

    private Cirkel binnenCirkel;
    private Cirkel buitencirkel;
    private double prijsPad;
    private double prijsOmheining;

    public Zwembad(double straalZwembad, double breedtePad, double prijsPad, double prijsOmheining){
        this.binnenCirkel = new Cirkel(straalZwembad);
        this.buitencirkel = new Cirkel(straalZwembad + breedtePad);
        this.prijsPad = prijsPad;
        this.prijsOmheining = prijsOmheining;
    }

    public double berekenPrijsPad(){
        double oppervlaktePad = buitencirkel.geefOppervlakte() - binnenCirkel.geefOppervlakte();
        return oppervlaktePad * this.prijsPad;
    }

    public double berekenPrijsOmheining(){
        return this.buitencirkel.geefOmtrek() * this.prijsOmheining;
    }

    public double totaalPrijs(){
        return berekenPrijsPad() + berekenPrijsOmheining();
    }
}
