public class Main {

    public static void visaPlats(Parkering p) {
        p.skrivUtPlats();
    }

    public static void main(String[] args) {
        Bil bil = new Bil("ABC123");
        Motorcykel mc = new Motorcykel("XYZ789");
        Elbil el = new Elbil("EL1234");

        visaPlats(bil);
        visaPlats(mc);
        visaPlats(el);


        bil.setTimmar(2);
        bil.setTimmar(0);
        System.out.println("Timmar efter stopp: " + bil.getTimmar());

        mc.skrivPrislista();

        System.out.println("Antal parkeringar: " + Parkering.getAntalParkeringar());
    }
}