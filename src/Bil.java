public class Bil extends Parkering{
    public Bil(String regnr) {
        super(regnr, 30.0);
    }

    @Override
    public void skrivUtPlats() {
        System.out.println("Bil " + getRegnr() + " står på en vanlig plats");
    }
}
