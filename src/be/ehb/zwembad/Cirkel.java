package be.ehb.zwembad;

public class Cirkel {

    private double straal;
    private String kleur = "Wit";

    public Cirkel(double straal) {
        this.straal = straal;
    }

    public double geefOppervlakte(){
        return this.straal * this.straal * Math.PI;
    }

    public double geefOmtrek(){
        return 2 * this.straal * Math.PI;
    }
}
