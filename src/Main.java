import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println();
        System.out.println("Välkommen till Verktygsboden!");

        VerktygsRegister register = new VerktygsRegister();
        boolean meny = true;
        Inloggning inloggning = new Inloggning();

        while (meny) {
            System.out.println("=====MENY=====");
            System.out.println("1. Visa verktyg");
            System.out.println("2. sök verktyg");
            System.out.println("3. Lägg till verktyg");
            System.out.println("4. Ändra verktyg");
            System.out.println("5. Ta bort verktyg");
            System.out.println("6. Logga in");
            System.out.println("7. Avsluta");
            System.out.println("Menyval : ");

            try {
                Scanner scanner = new Scanner(System.in);
                String rad = scanner.nextLine().strip();
                int nummer = Integer.parseInt(rad);
                if (nummer == 1) {
                    System.out.println("Alla verktyg");
                    register.visaAllaVerktyg();
                } else if (nummer == 2) {

                    System.out.println("Söka verktyg efter namn eller volt?");
                    String sokning = scanner.nextLine();

                    register.sokVerktyg(sokning);




                } else if (nummer == 3) {

                        if (inloggning.isAdmin()) {

                            System.out.println("1. Manuellt verktyg");
                            System.out.println("2. Elverktyg");

                            int val = Integer.parseInt(scanner.nextLine());

                            if (val == 1) {

                                System.out.println("Namn:");
                                String namn = scanner.nextLine();

                                System.out.println("Dygnspris:");
                                int dygnspris = Integer.parseInt(scanner.nextLine());

                                register.laggTillVerktyg(
                                        new ManuelltVerktyg(namn, dygnspris));

                            } else if (val == 2) {

                                System.out.println("Namn:");
                                String namn = scanner.nextLine();

                                System.out.println("Dygnspris:");
                                int dygnspris = Integer.parseInt(scanner.nextLine());

                                System.out.println("Watt:");
                                int watt = Integer.parseInt(scanner.nextLine());

                                System.out.println("Volt:");
                                int volt = Integer.parseInt(scanner.nextLine());

                                register.laggTillVerktyg(
                                        new ElVerktyg(namn, dygnspris, watt, volt));

                            } else {

                                System.out.println("Ogiltigt val.");
                            }

                        } else {

                            System.out.println("Endast admin kan lägga till verktyg.");
                        }







                } else if (nummer == 4) {

                    if (inloggning.isAdmin()) {

                        System.out.println("Ange verktygets ID:");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.println("Ange nytt dygnspris:");
                        int nyttPris = Integer.parseInt(scanner.nextLine());

                        register.uppdateraDygnspris(id, nyttPris);

                    } else {
                        System.out.println("Endast admin kan ändra dygnspriset.");
                    }
                } else if (nummer == 5) {

                    if (inloggning.isAdmin()) {
                        System.out.println("Ange verktygets ID på det verktyg du vill ta bort:");
                        int id = Integer.parseInt(scanner.nextLine());

                        register.taBortVerktyg(id);

                    } else {
                        System.out.println("Endast admin kan ta bort verktyg.");
                    }


                } else if (nummer == 6) {
                    System.out.println("Användarnamn:");
                    String anvandarnamn = scanner.nextLine();

                    System.out.println("Lösenord:");
                    String losenord = scanner.nextLine();

                    if (inloggning.loggaIn(anvandarnamn, losenord)) {
                        System.out.println("Inloggad som: " +
                                inloggning.getRoll());}

                } else if (nummer == 7) {
                    System.out.println("Programmet avslutas");
                    break;
                } else {
                    System.out.println("Ogiltigt menyval.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Du måste skriva en siffra.");

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
