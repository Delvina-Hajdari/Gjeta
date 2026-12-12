package business.raportimi;
import business.perbashket.Banori;
import java.time.LocalDate;

public class RaportimIHumbur extends Raportimi {

    private final LocalDate dataHumbjes;

    public RaportimIHumbur(String titulli, String pershkrimi, Kategoria kategoria,Vendndodhja vendndodhja, Banori autori, LocalDate dataHumbjes) {
        super(titulli, pershkrimi, kategoria, vendndodhja, autori);
        this.dataHumbjes = dataHumbjes;
    }

    @Override
    public String lloji() {
        return "humbur";
    }

    public LocalDate getDataHumbjes() {
        return dataHumbjes;
    }
}
