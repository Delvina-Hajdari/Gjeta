package business.perbashket;

public class Banori {

    private final String kodi;
    private final String emri;
    private final String mbiemri;
    private final String email;
    private final String nrTelefoni;

    public Banori(String kodi, String emri, String mbiemri, String email, String nrTelefoni) {
        this.kodi = kodi;
        this.emri = emri;
        this.mbiemri = mbiemri;
        this.email = email;
        this.nrTelefoni = nrTelefoni;
    }

    public String getKodi() {
        return kodi;
    }

    public String getEmri() {
        return emri;
    }

    public String getMbiemri() {
        return mbiemri;
    }

    public String getEmail() {
        return email;
    }

    public String getNrTelefoni() {
        return nrTelefoni;
    }

    public String emriIPlote() {
        return emri + " " + mbiemri;
    }

    @Override
    public String toString() {
        return emriIPlote() + " (" + email + ")";
    }
}
