public class Motorcykel extends Parkering {
    public Motorcykel(String regnr) {
        super(regnr, 15.0);
    }

    @Override
    public void skrivUtPlats() {
        System.out.println("Motorcykel " + getRegnr() + " står på en mc-plats");
    }
}
