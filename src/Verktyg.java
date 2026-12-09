// Abstract superclass containing common properties and methods

public abstract class Verktyg {

    // Common properties of every verktyg.
    private final String namn;
    private int dygnspris;
    private boolean uthyrd;

    // Shared counter for all created verktyg.
    private static int antalVerktyg = 0;
    private final int verktygId; // Each verktyg has its own unique ID.

    // Constructor - Initializes the common properties of a new verktyg.
    public Verktyg(String namn, int dygnspris) {
        this.namn = namn;

        if (dygnspris > 0) {
            this.dygnspris = dygnspris;
        } else {
            throw new IllegalArgumentException("Ogiltigt dygnspris!");// Prevents object creation with an invalid price.
        }

        this.uthyrd = false;

        antalVerktyg++; // Increases the counter by 1 for every new verktyg.
        this.verktygId = antalVerktyg; // Assigns a unique ID to the newly created verktyg.
    }

    // Getters - Provide access to the private fields of the verktyg.

    public String getNamn() {
        return namn;
    }

    public int getVerktygId() {
        return verktygId;
    }

    public static int getAntalVerktyg() {
        return antalVerktyg;
    }

    // Getter - Returns whether the verktyg is currently rented out.
    public boolean isUthyrd() {
        return uthyrd;
    }

    public int getDygnspris() {
        return dygnspris;
    }
    // Setter - Updates the daily rental price only if it is greater than 0.
    public void setDygnspris(int dygnspris) {
        if (dygnspris > 0) {
            this.dygnspris = dygnspris;
        } else {
            System.out.println("Ogiltigt dygnspris!");
        }
    }


    // Rents out the verktyg only if it is available.
    public boolean hyr() {
        if (uthyrd == false) {
            this.uthyrd = true;
            return true; // Rental successful.
        } else {
            return false; // The verktyg is already rented out.
        }
    }

    // Returns the verktyg only if it is currently rented out.
    public boolean aterlamna() {
        if (uthyrd == true) {
            this.uthyrd = false;
            return true; // Return successful.
        } else {
            return false; // The verktyg is not rented out.
        }
    }

    // Calculates the total rental cost based on the number of days.
    public int beraknaHyreskostnad(int antalDagar) {
        if (antalDagar > 0) {
            return dygnspris * antalDagar;
        } else {
            System.out.println("Ogiltigt antal dagar!");
            return 0;
        }
    }

    // Converts the boolean rental status into readable text.
    public String getStatus() {
        if (uthyrd == true) {
            return "Uthyrd";
        } else {
            return "Tillgänglig";
        }
    }

    // Abstract method - Each concrete subclass must provide
    public abstract void showInfo();
}