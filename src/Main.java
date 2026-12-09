public class Main {

    public static void main(String[] args) {

        System.out.println("Välkommen till Verktygsboden!");
        System.out.println();
        ElVerktyg spikpistol = new ElVerktyg("spikpistol", 200, 500, 18);
        ManuelltVerktyg hammare = new ManuelltVerktyg("hammare", 70);
        spikpistol.showInfo();
        hammare.showInfo();


    }
}
