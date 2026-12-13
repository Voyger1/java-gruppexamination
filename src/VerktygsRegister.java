
import java.util.ArrayList;

public class VerktygsRegister {

    private ArrayList<Verktyg> verktygLista = new ArrayList<>();

    public VerktygsRegister() {
        verktygLista.add(new ElVerktyg("Spikpistol", 200, 500, 8));
        verktygLista.add(new ElVerktyg("Borrmaskin", 150, 800, 18));
        verktygLista.add(new ManuelltVerktyg("Hammare", 70));
        verktygLista.add(new ManuelltVerktyg("Skruvmejsel", 40));
    }

    public void laggTillVerktyg(Verktyg verktyg) {
        if (verktyg == null) {
            System.out.println("Ogiltigt verktyg!");
            return;
        }

        verktygLista.add(verktyg);
        System.out.println("Verktyget har lagts till!");
    }

    public boolean taBortVerktyg(int id) {

        for (int i = 0; i < verktygLista.size(); i++) {

            if (verktygLista.get(i).getVerktygId() == id) {
                verktygLista.remove(i);
                System.out.println("Verktyget har tagits bort!");
                return true;
            }
        }

        System.out.println("Det finns inget verktyg med detta ID.");
        return false;
    }

    public boolean uppdateraDygnspris(int id, int nyttPris) {

        if (nyttPris <= 0) {
            System.out.println("Priset måste vara större än 0.");
            return false;
        }

        for (Verktyg verktyg : verktygLista) {

            if (verktyg.getVerktygId() == id) {
                verktyg.setDygnspris(nyttPris);
                System.out.println("Priset har uppdaterats!");
                return true;
            }
        }

        System.out.println("Det finns inget verktyg med detta ID.");
        return false;
    }

    public void visaAllaVerktyg() {

        for (Verktyg verktyg : verktygLista) {
            verktyg.showInfo();
            System.out.println("-------------------");
        }
    }
    public void sokVerktyg(String sokning) {

        boolean hittad = false;

        for (Verktyg v : verktygLista) {

            if (v.getNamn().toLowerCase().contains(sokning.toLowerCase())) {
                v.showInfo();
                hittad = true;
            }

            else if (v instanceof ElVerktyg) {
                ElVerktyg e = (ElVerktyg) v;

                if (String.valueOf(e.getVolt()).contains(sokning)) {
                    e.showInfo();
                    hittad = true;
                }
            }
        }

        if (!hittad) {
            System.out.println("Inga träffar hittades.");
        }
    }
            }



