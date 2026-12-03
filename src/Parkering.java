public abstract class Parkering {
    private static int antalParkeringar = 0;

    private final String regnr;
    private final double timtaxa;
    private int timmar;

    public Parkering(String regnr, double timtaxa) {
        this.regnr = regnr;
        this.timtaxa = timtaxa;
        antalParkeringar++;
    }

    public String getRegnr() { return regnr; }
    public double getTimtaxa() { return timtaxa; }
    public int getTimmar() { return timmar; }
    public static int getAntalParkeringar() { return antalParkeringar; }

    public void setTimmar(int timmar) {
        if (timmar > 0)  {
            this.timmar = timmar;
        } else {
            System.out.println("Kan inte sätta antalet timmar till " + timmar + ".");
        }
    }

    public double beraknaPris() {
        return timmar * timtaxa;
    }

    public void skrivPrislista() {
        for (int tim = 1; tim <= 3; tim++) {
            System.out.println(tim + " tim för " + regnr + ": " + (tim * timtaxa) + " kr");
        }
    }

    public abstract void skrivUtPlats();
}
