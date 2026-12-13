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
    
}
