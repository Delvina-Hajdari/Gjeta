package data.kerkimi;
import business.kerkimi.KerkesaPerKthim;
import java.util.ArrayList;

public class KerkesaRepository {
    private ArrayList<KerkesaPerKthim> kerkesat = new ArrayList<>();
    private int numeruesi = 1;

    public void ruaj(KerkesaPerKthim kerkesa) {
        kerkesa.setKodi("K" + numeruesi);
        numeruesi++;
        kerkesat.add(kerkesa);
    }

    public ArrayList<KerkesaPerKthim> teGjitha() {
        return kerkesat;
    }

    public KerkesaPerKthim gjej(String kodi) {
        for (int i=0; i<kerkesat.size(); i++) {
            KerkesaPerKthim k=kerkesat.get(i);
            if (k.getKodi().equals(kodi)) {
                return k;
            }
        }
        return null;
    }
}