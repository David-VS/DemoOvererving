package be.ehb;

public class DoosGegevens implements Comparable<DoosGegevens>{
    private int waarde;

    public DoosGegevens(int waarde) {
        this.waarde = waarde;
    }

    public int getWaarde() {
        return waarde;
    }

    @Override
    public int compareTo(DoosGegevens o) {
        return this.waarde - o.waarde;
    }

    @Override
    public String toString() {
        return "DoosGegevens{" +
                "waarde=" + waarde +
                '}';
    }
}
