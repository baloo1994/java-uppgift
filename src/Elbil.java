public class Elbil extends Parkering{
    public Elbil(String regnr) {
        super(regnr, 35.0);
    }


    @Override
    public void skrivUtPlats() {
        System.out.println("Elbil " + getRegnr() + " står vid en laddplats");
    }
}
