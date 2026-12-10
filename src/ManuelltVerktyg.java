public class ManuelltVerktyg extends Verktyg {

    public ManuelltVerktyg(String namn, int dygnspris) {
        super(namn, dygnspris);
    }
@Override
    public void showInfo() {
        System.out.println("Verktygs-ID: " + getVerktygId());
        System.out.println("Namn: " + getNamn());
        System.out.println("Dygnspris: " + getDygnspris() + " kr");
        System.out.println("Status: " + getStatus());
    }
}
