public class Inloggning {

    private final String adminNamn = "admin";
    private final String adminLosenord = "admin123";

    private final String kundNamn = "kund";
    private final String kundLosenord = "kund123";

    private String roll = "";

    public boolean loggaIn(String anvandarnamn, String losenord) {

        if (anvandarnamn.equals(adminNamn) &&
                losenord.equals(adminLosenord)) {

            this.roll = "admin";
            return true;

        } else if (anvandarnamn.equals(kundNamn) &&
                losenord.equals(kundLosenord)) {

            this.roll = "kund";
            return true;

        } else {

            this.roll = "";
            System.out.println("Inloggningen misslyckades. \nVänligen kontrollera ditt användarnamn " +
                    "\noch lösenord och försök igen.");
            return false;
        }
    }

    public String getRoll() {
        return roll;
    }

    public boolean isAdmin() {

        if (roll.equals("admin")) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isInloggad() {

        if (roll.equals("admin") || roll.equals("kund")) {
            return true;
        } else {
            return false;
        }
    }

    public void loggaUt() { // whenever the logged person admin/kund logs out then roll sets to empty.
        this.roll = "";
    }
}
