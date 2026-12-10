public class VerktygTest {
    public static void main(String[] args) {
        System.out.println("===== VERKTYGSBODEN - TESTING ENVIRONMENT =====");
        System.out.println("Testing methods before integrating them into the main application.");

        // Test 1 - Create objects from both subclasses.
        ElVerktyg spikpistol = new ElVerktyg("spikpistol", 200, 500, 18);
        ManuelltVerktyg hammare = new ManuelltVerktyg("hammare", 70);

        System.out.println("\n===== TEST 1: SKAPA VERKTYG =====");

        spikpistol.showInfo();
        System.out.println();
        hammare.showInfo();


        // Test 2 - Test getters and unique IDs.
        System.out.println("\n===== TEST 2: GETTERS =====");

        System.out.println("Namn: " + spikpistol.getNamn());
        System.out.println("Dygnspris: " + spikpistol.getDygnspris());
        System.out.println("Spikpistol ID: " + spikpistol.getVerktygId());
        System.out.println("Hammare ID: " + hammare.getVerktygId());
        System.out.println("Antal verktyg: " + Verktyg.getAntalVerktyg());


        // Test 3 - Update the daily rental price.
        System.out.println("\n===== TEST 3: ÄNDRA DYGNSPRIS =====");

        System.out.println("Tidigare pris: " + spikpistol.getDygnspris());

        spikpistol.setDygnspris(250);

        System.out.println("Nytt pris: " + spikpistol.getDygnspris());


        // Test 4 - Attempt to set an invalid daily rental price.
        System.out.println("\n===== TEST 4: OGILTIGT DYGNSPRIS =====");

        spikpistol.setDygnspris(-100);
        spikpistol.setDygnspris(0);

        System.out.println("Oförändrat pris: " + spikpistol.getDygnspris());


        // Test 5 - Rent out the spikpistol.
        System.out.println("\n===== TEST 5: HYR VERKTYG =====");

        System.out.println("Status före: " + spikpistol.getStatus());
        System.out.println("Uthyrning lyckades: " + spikpistol.hyr());
        System.out.println("Status efter: " + spikpistol.getStatus());
        System.out.println("Är uthyrd: " + spikpistol.isUthyrd());


        // Test 6 - Attempt to rent an already rented verktyg.
        System.out.println("\n===== TEST 6: REDAN UTHYRD =====");

        System.out.println("Uthyrning lyckades: " + spikpistol.hyr());
        System.out.println("Status: " + spikpistol.getStatus());


        // Test 7 - Calculate the rental cost for 3 days.
        System.out.println("\n===== TEST 7: HYRESKOSTNAD =====");

        System.out.println("Total hyreskostnad: " + spikpistol.beraknaHyreskostnad(3) + " kr");


        // Test 8 - Calculate the rental cost with invalid days.
        System.out.println("\n===== TEST 8: OGILTIGT ANTAL DAGAR =====");

        System.out.println("Hyreskostnad: " + spikpistol.beraknaHyreskostnad(0));
        System.out.println("Hyreskostnad: " + spikpistol.beraknaHyreskostnad(-3));


        // Test 9 - Return the rented spikpistol.
        System.out.println("\n===== TEST 9: ÅTERLÄMNA VERKTYG =====");

        System.out.println("Återlämning lyckades: " + spikpistol.aterlamna());
        System.out.println("Status: " + spikpistol.getStatus());
        System.out.println("Är uthyrd: " + spikpistol.isUthyrd());


        // Test 10 - Attempt to return an available verktyg.
        System.out.println("\n===== TEST 10: REDAN TILLGÄNGLIG =====");

        System.out.println("Återlämning lyckades: " + spikpistol.aterlamna());
        System.out.println("Status: " + spikpistol.getStatus());


        // Test 11 - Test inherited methods using ManuelltVerktyg.
        System.out.println("\n===== TEST 11: MANUELLT VERKTYG =====");

        hammare.setDygnspris(100);

        System.out.println("Nytt dygnspris: " + hammare.getDygnspris());
        System.out.println("Uthyrning lyckades: " + hammare.hyr());
        System.out.println("Status: " + hammare.getStatus());
        System.out.println("Hyreskostnad för 5 dagar: " + hammare.beraknaHyreskostnad(5) + " kr");
        System.out.println("Återlämning lyckades: " + hammare.aterlamna());
        System.out.println("Status: " + hammare.getStatus());


        // Test 12 - Attempt to create verktyg with invalid prices.
        System.out.println("\n===== TEST 12: KONSTRUKTORVALIDERING =====");

        try {
            new ElVerktyg("spikpistol", -200, 500, 18);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new ManuelltVerktyg("hammare", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Antal skapade verktyg: " + Verktyg.getAntalVerktyg());


        // Test 13 - Demonstrate polymorphism.
        System.out.println("\n===== TEST 13: POLYMORFISM =====");

        Verktyg verktyg1 = spikpistol;
        Verktyg verktyg2 = hammare;

        verktyg1.showInfo();
        System.out.println();
        verktyg2.showInfo();
        System.out.println("\n===== WELCOME TO OUR CODE TESTING PLAYGROUND =====");
        System.out.println("Here we can experiment with and test methods from all \n" +
                "our classes before integrating them into the main application.");










        // End of testing.
        System.out.println("\n===== ALLA TESTER GENOMFÖRDA =====");
    }
}