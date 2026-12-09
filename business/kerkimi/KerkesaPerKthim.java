package business.kerkimi;

import business.perbashket.Banori;
import business.raportimi.Raportimi;
import java.time.LocalDate;

public class KerkesaPerKthim {

    private String kodi;
    private final LocalDate data;
    private final String deshmiaKthimit;
    private GjendjaKerkeses gjendja;
    private final Banori kerkuesi;
    private final Raportimi raportimi;

    public KerkesaPerKthim(Banori kerkuesi, Raportimi raportimi, String deshmiaKthimit) {
        this.kerkuesi = kerkuesi;
        this.raportimi = raportimi;
        this.deshmiaKthimit = deshmiaKthimit;
        this.data = LocalDate.now();
        this.gjendja = GjendjaKerkeses.E_DERGUAR;
    }

    public String getKodi() {
        return kodi;
    }

    public void setKodi(String kodi) {
        this.kodi = kodi;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDeshmiaKthimit() {
        return deshmiaKthimit;
    }

    public GjendjaKerkeses getGjendja() {
        return gjendja;
    }

    public void setGjendja(GjendjaKerkeses gjendja) {
        this.gjendja = gjendja;
    }

    public Banori getKerkuesi() {
        return kerkuesi;
    }

    public Raportimi getRaportimi() {
        return raportimi;
    }

    @Override
    public String toString() {
        return kodi + " | " + raportimi.getKodi() + " | " + kerkuesi.emriIPlote()
                + " | " + gjendja;
    }
}