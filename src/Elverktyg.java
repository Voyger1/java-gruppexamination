
public class ElVerktyg extends Verktyg {

    private int watt;
    private int volt;

    public ElVerktyg(String namn, int dygnspris, int watt, int volt) {
        super(namn, dygnspris);

        if (watt <= 0 || volt <= 0) {
            throw new IllegalArgumentException("Watt och volt måste vara större än 0!");
        }

        this.watt = watt;
        this.volt = volt;
    }

    public int getWatt() {
        return watt;
    }

    public int getVolt() {
        return volt;
    }

    @Override
    public void showInfo() {
        System.out.println("Verktygs-ID: " + getVerktygId());
        System.out.println("Namn: " + getNamn());
        System.out.println("Dygnspris: " + getDygnspris() + " kr");
        System.out.println("Status: " + getStatus());
        System.out.println("Effekt: " + watt + " W");
        System.out.println("Spänning: " + volt + " V");
    }
}
