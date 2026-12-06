package business.raportimi;
public class Kategoria {
    private final String emri;
    private final String pershkrimi;

    public Kategoria(String emri, String pershkrimi) {
        this.emri = emri;
        this.pershkrimi = pershkrimi;
    }

    public String getEmri() {
        return emri;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }

    @Override
    public String toString() {
        return emri;
    }
} 
