package data.kerkimi;

import business.kerkimi.KerkesaPerKthim;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KerkesaRepository {

    private final List<KerkesaPerKthim> kerkesat = new ArrayList<>();
    private int numeruesi = 1;

    public void ruaj(KerkesaPerKthim kerkesa) {
        kerkesa.setKodi("K" + numeruesi);
        numeruesi++;
        kerkesat.add(kerkesa);
    }

    public List<KerkesaPerKthim> teGjitha() {
        return Collections.unmodifiableList(kerkesat);
    }

    public KerkesaPerKthim gjej(String kodi) {
        for (KerkesaPerKthim kerkesa : kerkesat) {
            if (kerkesa.getKodi().equalsIgnoreCase(kodi)) {
                return kerkesa;
            }
        }
        return null;
    }
}