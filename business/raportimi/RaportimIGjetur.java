package business.raportimi;
import business.perbashket.Banori;
import java.time.LocalDate;

public class RaportimIGjetur extends Raportimi{
    private final LocalDate dataGjetjes;
    public RaportimIGjetur(String titulli,String pershkrimi,Kategoria kategoria,Vendndodhja vendndodhja,Banori autori,LocalDate dataGjetjes) {
        super(titulli,pershkrimi,kategoria,vendndodhja,autori);
        this.dataGjetjes=dataGjetjes;
    }

    @Override
    public String lloji(){
        return "gjetur";
    }
    public LocalDate getDataGjetjes(){
        return dataGjetjes;
    }
}
