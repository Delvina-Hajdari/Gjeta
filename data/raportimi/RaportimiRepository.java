package data.raportimi;
import business.raportimi.Kategoria;
import business.raportimi.Raportimi;
import business.raportimi.Vendndodhja;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RaportimiRepository {
    private List<Raportimi> raportimet = new ArrayList<>();
    private List<Kategoria> kategorite = new ArrayList<>();
    private List<Vendndodhja> vendndodhjet = new ArrayList<>();
    private int numeruesi = 1;

    public void ruajKategori(Kategoria kategoria) {
        kategorite.add(kategoria);
    }

    public void ruajVendndodhje(Vendndodhja vendndodhja) {
        vendndodhjet.add(vendndodhja);
    }

    public void ruajRaportim(Raportimi raportimi) {
        raportimi.setKodi("R" + numeruesi);
        numeruesi++;
        raportimet.add(raportimi);
    }

    public List<Raportimi> teGjitha() {
        return Collections.unmodifiableList(raportimet);
    }

    public List<Kategoria> kategorite() {
        return Collections.unmodifiableList(kategorite);
    }

    public List<Vendndodhja> vendndodhjet() {
        return Collections.unmodifiableList(vendndodhjet);
    }

    public Raportimi gjej(String kodi) {
        for (int i = 0; i < raportimet.size(); i++) {
            if (raportimet.get(i).getKodi().equalsIgnoreCase(kodi)) {
                return raportimet.get(i);
            }
        }
        return null;
    }

    public Kategoria gjejKategori(String emri) {
        for (int i = 0; i < kategorite.size(); i++) {
            if (kategorite.get(i).getEmri().equalsIgnoreCase(emri)) {
                return kategorite.get(i);
            }
        }
        return null;
    }

    public Vendndodhja gjejVendndodhje(String adresa) {
        for (int i = 0; i < vendndodhjet.size(); i++) {
            if (vendndodhjet.get(i).getAdresa().equals(adresa)) {
                return vendndodhjet.get(i);
            }
        }
        return null;
    }
}
