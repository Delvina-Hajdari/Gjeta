package business.raportimi;

import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Raportimi {

    private String kodi;
    private final String titulli;
    private String pershkrimi;
    private GjendjaRaportimit gjendja;
    private final Kategoria kategoria;
    private final Vendndodhja vendndodhja;
    private final Banori autori;
    private final List<Fotografia> fotografite = new ArrayList<>();

    protected Raportimi(String titulli,String pershkrimi,Kategoria kategoria,Vendndodhja vendndodhja,Banori autori) {
        if (titulli == null) {
            throw new GabimGjeta("Titulli nuk mund të jetë null.");
        }
        if (kategoria == null) {
            throw new GabimGjeta("Kategoria nuk mund të jetë null.");
        }
        if (vendndodhja == null) {
            throw new GabimGjeta("Vendndodhja nuk mund të jetë null.");
        }
        if (autori == null) {
            throw new GabimGjeta("Autori nuk mund të jetë null.");
        }
        this.titulli = titulli;
        this.pershkrimi = pershkrimi;
        this.kategoria = kategoria;
        this.vendndodhja = vendndodhja;
        this.autori = autori;
        this.gjendja = GjendjaRaportimit.AKTIV;
    }

    public abstract String lloji();

    public void shtoFoto(Fotografia fotografia) {
        if (fotografia == null) {
            throw new GabimGjeta("Fotografia nuk mund të jetë null.");
        }
        fotografite.add(fotografia);
    }

    public String getKodi() {
        return kodi;
    }

    public void setKodi(String kodi) {
        this.kodi = kodi;
    }

    public String getTitulli() {
        return titulli;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }

    public void setPershkrimi(String pershkrimi) {
        this.pershkrimi = pershkrimi;
    }

    public GjendjaRaportimit getGjendja() {
        return gjendja;
    }

    public void setGjendja(GjendjaRaportimit gjendja) {
        if (gjendja == null) {
            throw new GabimGjeta("Gjendja nuk mund të jetë null.");
        }
        this.gjendja = gjendja;
    }

    public Kategoria getKategoria() {
        return kategoria;
    }

    public Vendndodhja getVendndodhja() {
        return vendndodhja;
    }

    public Banori getAutori() {
        return autori;
    }

    public List<Fotografia> getFotografite() {
        return Collections.unmodifiableList(fotografite);
    }

    @Override
    public String toString() {
        return kodi+" | "+lloji()+" | " +titulli+" | "+kategoria+" | "+vendndodhja+" | "+gjendja;
    }
}
