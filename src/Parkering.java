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

    public abstract void skrivUtPlats();
}
