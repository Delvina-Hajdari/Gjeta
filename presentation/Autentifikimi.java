package presentation;

import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import data.perbashket.BanoriRepository;
import java.util.ArrayList;

public class Autentifikimi {

    private final BanoriRepository repository;
    private Banori banoriAktual;

    public Autentifikimi(BanoriRepository repository) {
        this.repository = repository;
    }

    public Banori regjistro(String emri, String mbiemri, String email, String nrTelefoni) {
        if (emri == null || emri.isBlank() || email == null || email.isBlank()) {
            throw new GabimGjeta("Emri dhe email-i janë të detyrueshëm.");
        }
        if (repository.gjejMeEmail(email.trim()) != null) {
            throw new GabimGjeta("Ky email është i regjistruar.");
        }
        Banori banori = repository.ruaj(emri.trim(),
                mbiemri == null ? "" : mbiemri.trim(),
                email.trim(),
                nrTelefoni == null ? "" : nrTelefoni.trim());
        banoriAktual = banori;
        return banori;
    }

    public Banori hyr(String email) {
        if (email == null || email.isBlank()) {
            throw new GabimGjeta("Email-i është i detyrueshëm.");
        }
        Banori banori = repository.gjejMeEmail(email.trim());
        if (banori == null) {
            throw new GabimGjeta("Banori nuk u gjet.");
        }
        banoriAktual = banori;
        return banori;
    }

    public Banori aktual() {
        if (banoriAktual == null) {
            throw new GabimGjeta("Duhet të jeni të kyçur.");
        }
        return banoriAktual;
    }

    public ArrayList<Banori> banoret() {
        return new ArrayList<>(repository.teGjithe());
    }
}