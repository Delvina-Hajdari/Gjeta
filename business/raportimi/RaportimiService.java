package business.raportimi;
import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import business.perbashket.Konfigurimi;
import data.raportimi.RaportimiRepository;
import java.time.LocalDate;
import java.util.ArrayList;

public class RaportimiService implements RaportimiFacade {
    private final RaportimiRepository repository;

    public RaportimiService(RaportimiRepository repository) {
        this.repository = repository;
    }

    public Kategoria shtoKategori(String emri, String pershkrimi) {
        kerkoTekst(emri, "Emri i kategorisë");
        if (repository.gjejKategori(emri) != null) {
            throw new GabimGjeta("Kategoria ekziston.");
        }
        Kategoria kategoria = new Kategoria(emri.trim(), pershkrimi == null ? "" : pershkrimi.trim());
        repository.ruajKategori(kategoria);
        return kategoria;
    }

    public Vendndodhja shtoVendndodhje(String adresa, String pershkrimi) {
        kerkoTekst(adresa, "Adresa");
        Konfigurimi.kontrolloLagjen(Konfigurimi.LAGJJA);
        if (repository.gjejVendndodhje(adresa) != null) {
            throw new GabimGjeta("Vendndodhja ekziston.");
        }
        Vendndodhja vendndodhja = new Vendndodhja(Konfigurimi.LAGJJA, adresa.trim(),
                pershkrimi == null ? "" : pershkrimi.trim());
        repository.ruajVendndodhje(vendndodhja);
        return vendndodhja;
    }

    public RaportimIHumbur krijoTeHumbur(Banori autori, String titulli, String pershkrimi,
                                        String emriKategorise, String adresa, LocalDate dataHumbjes) {
        RaportimIHumbur raportimi = new RaportimIHumbur( titulliIKontrolluar(titulli),tekstOpsional(pershkrimi),kategoriaEGateshme(emriKategorise),vendndodhjaEGateshme(adresa),autoriIKontrolluar(autori),dataEKontrolluar(dataHumbjes));
        repository.ruajRaportim(raportimi);
        return raportimi;
    }

    public RaportimIGjetur krijoTeGjetur(Banori autori, String titulli, String pershkrimi,String emriKategorise, String adresa, LocalDate dataGjetjes) {
        RaportimIGjetur raportimi = new RaportimIGjetur(
                titulliIKontrolluar(titulli),
                tekstOpsional(pershkrimi),
                kategoriaEGateshme(emriKategorise),
                vendndodhjaEGateshme(adresa),
                autoriIKontrolluar(autori),
                dataEKontrolluar(dataGjetjes));
        repository.ruajRaportim(raportimi);
        return raportimi;
    }

    public void perditesoPershkrimin(Banori autori, String kodi, String pershkrimiIRi) {
        Raportimi raportimi = raportimiIAutoritetit(autori, kodi);
        if (raportimi.getGjendja() != GjendjaRaportimit.AKTIV) {
            throw new GabimGjeta("Raportimi i mbyllur nuk përditësohet.");
        }
        raportimi.setPershkrimi(tekstOpsional(pershkrimiIRi));
    }

    public void ndryshoGjendjen(Banori autori, String kodi, GjendjaRaportimit gjendjaERe) {
        Raportimi raportimi = raportimiIAutoritetit(autori, kodi);
        if (gjendjaERe == null) {
            throw new GabimGjeta("Gjendja e re mungon.");
        }
        raportimi.setGjendja(gjendjaERe);
    }

    public void bashkangjitFoto(Banori autori, String kodi, String emriFotos) {
        Raportimi raportimi = raportimiIAutoritetit(autori, kodi);
        kerkoTekst(emriFotos, "Emri i fotos");
        raportimi.shtoFoto(new Fotografia(emriFotos.trim(), LocalDate.now()));
    }

    public ArrayList<Kategoria> kategorite() {
        return new ArrayList<>(repository.kategorite());
    }

    public ArrayList<Vendndodhja> vendndodhjet() {
        return new ArrayList<>(repository.vendndodhjet());
    }

    @Override
    public ArrayList<Raportimi> kerkoTeGjitha() {
        return new ArrayList<>(repository.teGjitha());
    }

    @Override
    public Raportimi gjej(String kodi) {
        if (kodi == null || kodi.isBlank()) {
            return null;
        }
        return repository.gjej(kodi.trim());
    }

    @Override
    public void mbyllRaportimin(String kodi) {
        Raportimi raportimi = gjej(kodi);
        if (raportimi == null) {
            throw new GabimGjeta("Raportimi nuk u gjet.");
        }
        raportimi.setGjendja(GjendjaRaportimit.I_MBYLLUR);
    }

    private Raportimi raportimiIAutoritetit(Banori autori, String kodi) {
        Banori iSigurt = autoriIKontrolluar(autori);
        Raportimi raportimi = gjej(kodi);
        if (raportimi == null) {
            throw new GabimGjeta("Raportimi nuk u gjet.");
        }
        if (!raportimi.getAutori().getKodi().equals(iSigurt.getKodi())) {
            throw new GabimGjeta("Vetëm autori i raportimit mund ta ndryshojë.");
        }
        return raportimi;
    }

    private Banori autoriIKontrolluar(Banori autori) {
        if (autori == null) {
            throw new GabimGjeta("Duhet të jeni të kyçur.");
        }
        return autori;
    }

    private String titulliIKontrolluar(String titulli) {
        kerkoTekst(titulli, "Emri i sendit");
        return titulli.trim();
    }

    private String tekstOpsional(String tekst) {
        return tekst == null ? "" : tekst.trim();
    }

    private LocalDate dataEKontrolluar(LocalDate data) {
        if (data == null) {
            throw new GabimGjeta("Data mungon.");
        }
        if (data.isAfter(LocalDate.now())) {
            throw new GabimGjeta("Data nuk mund të jetë në të ardhmen.");
        }
        return data;
    }

    private Kategoria kategoriaEGateshme(String emri) {
        kerkoTekst(emri, "Kategoria");
        Kategoria kategoria = repository.gjejKategori(emri);
        if (kategoria == null) {
            throw new GabimGjeta("Kategoria nuk ekziston.");
        }
        return kategoria;
    }

    private Vendndodhja vendndodhjaEGateshme(String adresa) {
        kerkoTekst(adresa, "Vendndodhja");
        Vendndodhja vendndodhja = repository.gjejVendndodhje(adresa);
        if (vendndodhja == null) {
            throw new GabimGjeta("Vendndodhja nuk ekziston në lagjen " + Konfigurimi.LAGJJA + ".");
        }
        return vendndodhja;
    }

    private void kerkoTekst(String vlere, String emriFushes) {
        if (vlere == null || vlere.isBlank()) {
            throw new GabimGjeta(emriFushes + " është i detyrueshëm.");
        }
    }
}
