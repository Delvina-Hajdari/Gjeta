package presentation;

import business.kerkimi.GjendjaKerkeses;
import business.kerkimi.KerkesaPerKthim;
import business.kerkimi.KerkimiService;
import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import business.perbashket.Konfigurimi;
import business.raportimi.GjendjaRaportimit;
import business.raportimi.RaportimIGjetur;
import business.raportimi.RaportimIHumbur;
import business.raportimi.Raportimi;
import business.raportimi.RaportimiService;
import data.kerkimi.KerkesaRepository;
import data.perbashket.BanoriRepository;
import data.raportimi.RaportimiRepository;
import java.time.LocalDate;
import java.util.ArrayList;

public class GjetaDemo {
    public static void main(String[] args) {
        BanoriRepository banoret = new BanoriRepository();
        RaportimiService raportimi = new RaportimiService(new RaportimiRepository());
        KerkimiService kerkimi = new KerkimiService(raportimi, new KerkesaRepository());
        Autentifikimi autentifikimi = new Autentifikimi(banoret);

        Banori delvina = autentifikimi.regjistro("Delvina", "Hajdari", "delvina@arberia.ks", "044111111");
        Banori aurora = autentifikimi.regjistro("Aurora", "Studente", "aurora@arberia.ks", "044222222");
    }
}