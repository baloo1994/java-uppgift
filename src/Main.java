public class Main {

    public static void visaPlats(Parkering p) {
        p.skrivUtPlats();
    }

    public static void main(String[] args) {
        Bil bil = new Bil("ABC123");
        Motorcykel mc = new Motorcykel("XYZ789");

        visaPlats(bil);
        visaPlats(mc);

        bil.setTimmar(2);
        bil.setTimmar(0);
        System.out.println("Timmar efter stopp: " + bil.getTimmar());

        mc.skrivPrislista();

        System.out.println("Antal parkeringar: " + Parkering.getAntalParkeringar());
    }
}