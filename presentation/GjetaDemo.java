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

        raportimi.shtoKategori("Çelësa", "Çelësa banese ose makine");
        raportimi.shtoKategori("Dokumente", "Leternjoftim, kartele");
        raportimi.shtoVendndodhje("Parku i Arbërisë", "afër sheshit");
        raportimi.shtoVendndodhje("Rruga e shkollës", "para hyrjes");

        RaportimIHumbur iHumbur = raportimi.krijoTeHumbur(delvina, "Çelësa banese", "tre çelësa në unazë", "Çelësa",
                "Parku i Arbërisë", LocalDate.now().minusDays(1));
        raportimi.bashkangjitFoto(delvina, iHumbur.getKodi(), "celesat.jpg");
        RaportimIGjetur iGjetur = raportimi.krijoTeGjetur(aurora, "Çelësa me unazë", "të gjetur te stolia", "Çelësa",
                "Parku i Arbërisë", LocalDate.now());

        ArrayList<Raportimi> sipasKategorise = kerkimi.kerko("", "Çelësa", "", "");
        ArrayList<Raportimi> vetemTeHumbura = kerkimi.kerko("banese", "", "Parku", "humbur");
        ArrayList<Raportimi> perputhjet = kerkimi.sugjeroPerputhje(iHumbur.getKodi());
        KerkesaPerKthim kerkesa = kerkimi.dergoKerkese(delvina, iGjetur.getKodi(),
                "Unaza ka tre çelësa dhe një varëse blu.");

        duhet(sipasKategorise.size() == 2, "kërkimi sipas kategorisë");
        duhet(vetemTeHumbura.size() == 1, "filtri humbur dhe emri");
        duhet(perputhjet.size() == 1 && perputhjet.get(0).getKodi().equals(iGjetur.getKodi()),
                "përputhja e kategorisë");
        duhet(iHumbur.getFotografite().size() == 1, "fotografia e agreguar");
        duhet(kerkesa.getGjendja() == GjendjaKerkeses.E_DERGUAR, "kërkesa e dërguar");

        try {
            kerkimi.pranoKerkesen(delvina, kerkesa.getKodi());
            duhet(false, "kërkuesi nuk e pranon kërkesën");
        } catch (GabimGjeta gabimi) {
            duhet(kerkesa.getGjendja() == GjendjaKerkeses.E_DERGUAR, "gjendja mbetet e dërguar");
        }

        kerkimi.pranoKerkesen(aurora, kerkesa.getKodi());
        duhet(kerkesa.getGjendja() == GjendjaKerkeses.E_PRANUAR, "autorja e pranon");
        duhet(iGjetur.getGjendja() == GjendjaRaportimit.I_MBYLLUR, "fasada e mbyll raportimin");
        duhet(kerkimi.kerko("", "Çelësa", "", "gjetur").isEmpty(), "i mbylluri nuk del në kërkim");

        duhet(iGjetur.getVendndodhja().getLagjia().equals(Konfigurimi.LAGJJA),
                "vendndodhja mbetet në lagjen e caktuar");
        try {
            raportimi.krijoTeHumbur(delvina, "  ", "pa emër", "Çelësa", "Parku i Arbërisë", LocalDate.now());
            duhet(false, "emri bosh nuk ruhet");
        } catch (GabimGjeta gabimi) {
            duhet(raportimi.kerkoTeGjitha().size() == 2, "raportimet e mëparshme mbeten");
        }

        System.out.println("GJETA demo: të gjitha kontrollet kaluan.");
        System.out.println(iHumbur);
        System.out.println(iGjetur);
        System.out.println(kerkesa);
    }

    private static void duhet(boolean kushti, String emri) {
        if (!kushti) {
            throw new IllegalStateException("Dështoi: " + emri);
        }
    }
}
