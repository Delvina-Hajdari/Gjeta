package business.raportimi;
import java.util.List;

public interface RaportimiFacade {
    List<Raportimi> kerkoTeGjitha();
    Raportimi gjej(String kodi);
    void mbyllRaportimin(String kodi);
}
