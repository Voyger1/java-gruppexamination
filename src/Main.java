import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("Välkommen till Verktygsboden!");
        System.out.println();
        ElVerktyg spikpistol = new ElVerktyg("spikpistol", 200, 500, 18);
        ManuelltVerktyg hammare = new ManuelltVerktyg("hammare", 70);
        VerktygsRegister register = new VerktygsRegister();
        spikpistol.showInfo();
        hammare.showInfo();
        boolean meny = true;
        Inloggning inloggning = new Inloggning();

        while (meny) {
            System.out.println("1. Visa verktyg");
            System.out.println("2. sök verktyg");
            System.out.println("3. Lägg till verktyg");
            System.out.println("4. Ändra verktyg");
            System.out.println("5. Ta bort verktyg");
            System.out.println("6. Logga in");
            System.out.println("7. Avsluta");

            Scanner scanner = new Scanner(System.in);
            String rad = scanner.nextLine().strip();
            int nummer = Integer.parseInt(rad);

            if (nummer == 1) {
                System.out.println("Alla verktyg");
                register.visaAllaVerktyg();
            } else if (nummer == 2) {
                System.out.println("Ange namn på verktyg:");
                String namn = scanner.nextLine();

                Verktyg hittatVerktyg = register.sokVerktyg(namn);

                if (hittatVerktyg != null) {
                    hittatVerktyg.showInfo();
                } else {
                    System.out.println("Verktyget hittades inte.");
                }
            } else if (nummer == 3) {
                System.out.println();
            } else if (nummer == 4) {
                System.out.println();
            } else if (nummer == 5) {
                System.out.println();
            } else if (nummer == 6) {
                System.out.println("Användarnamn:");
                String anvandarnamn = scanner.nextLine();

                System.out.println("Lösenord:");
                String losenord = scanner.nextLine();

                if (inloggning.loggaIn(anvandarnamn, losenord)) {

                    System.out.println("Inloggad som: " +
                            inloggning.getRoll());

                } else if (nummer == 7) {
                    System.out.println("Programmet avslutas");
                    break;
                }
            }

        }
    }
}
