package business.kerkimi;

import java.time.LocalDate;

public class Kerkimi {

    private final String emri;
    private final String kategoria;
    private final String vendndodhja;
    private final String lloji;
    private final LocalDate dataKerkimit;

    public Kerkimi(String emri, String kategoria, String vendndodhja, String lloji) {
        this.emri = emri == null ? "" : emri.trim();
        this.kategoria = kategoria == null ? "" : kategoria.trim();
        this.vendndodhja = vendndodhja == null ? "" : vendndodhja.trim();
        this.lloji = lloji == null ? "" : lloji.trim();
        this.dataKerkimit = LocalDate.now();
    }

    public String getEmri() {
        return emri;
    }

    public String getKategoria() {
        return kategoria;
    }

    public String getVendndodhja() {
        return vendndodhja;
    }

    public String getLloji() {
        return lloji;
    }

    public LocalDate getDataKerkimit() {
        return dataKerkimit;
    }
}
