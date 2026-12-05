package data.perbashket;

import business.perbashket.Banori;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BanoriRepository {

    private final List<Banori> banoret = new ArrayList<>();
    private int numeruesi = 1;

    public Banori ruaj(String emri, String mbiemri, String email, String nrTelefoni) {
        Banori banori = new Banori("B" + numeruesi, emri, mbiemri, email, nrTelefoni);
        numeruesi++;
        banoret.add(banori);
        return banori;
    }

    public Banori gjejMeEmail(String email) {
        for (Banori banori : banoret) {
            if (banori.getEmail().equalsIgnoreCase(email)) {
                return banori;
            }
        }
        return null;
    }

    public List<Banori> teGjithe() {
        return Collections.unmodifiableList(banoret);
    }
}