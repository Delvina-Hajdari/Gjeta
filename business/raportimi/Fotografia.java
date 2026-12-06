package business.raportimi;
import java.time.LocalDate;

public class Fotografia {

    private final String emriFotos;
    private final LocalDate dataNgarkimit;

    public Fotografia(String emriFotos, LocalDate dataNgarkimit) {
        this.emriFotos = emriFotos;
        this.dataNgarkimit = dataNgarkimit;
    }

    public String getEmriFotos() {
        return emriFotos;
    }

    public LocalDate getDataNgarkimit() {
        return dataNgarkimit;
    }

    @Override
    public String toString() {
        return emriFotos + " (" + dataNgarkimit + ")";
    }
}
