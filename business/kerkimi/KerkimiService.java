package business.kerkimi;

import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import business.raportimi.GjendjaRaportimit;
import business.raportimi.RaportimIGjetur;
import business.raportimi.RaportimIHumbur;
import business.raportimi.Raportimi;
import business.raportimi.RaportimiFacade;
import data.kerkimi.KerkesaRepository;
import java.util.ArrayList;
import java.util.List;

public class KerkimiService {

    private final RaportimiFacade raportimiFacade;
    private final KerkesaRepository repository;
    private final List<StrategjiaKerkimit> strategjite;

    public KerkimiService(RaportimiFacade raportimiFacade, KerkesaRepository repository) {
        this.raportimiFacade = raportimiFacade;
        this.repository = repository;
        this.strategjite = List.of(
                new KerkimSipasEmrit(),
                new KerkimSipasKategorise(),
                new KerkimSipasVendndodhjes());
    }

    public List<Raportimi> kerko(String emri, String kategoria, String vendndodhja, String lloji) {
        Kerkimi kerkimi = new Kerkimi(emri, kategoria, vendndodhja, lloji);
        List<Raportimi> rezultati = new ArrayList<>();
        for (Raportimi raportimi : raportimiFacade.kerkoTeGjitha()) {
            if (raportimi.getGjendja() != GjendjaRaportimit.AKTIV) {
                continue;
            }
            if (!llojiPerputhet(raportimi, kerkimi.getLloji())) {
                continue;
            }
            if (strategjitePerputhen(raportimi, kerkimi)) {
                rezultati.add(raportimi);
            }
        }
        return rezultati;
    }

    public List<Raportimi> sugjeroPerputhje(String kodiRaportimit) {
        Raportimi burimi = raportimiIGateshem(kodiRaportimit);
        List<Raportimi> perputhjet = new ArrayList<>();
        for (Raportimi tjeter : raportimiFacade.kerkoTeGjitha()) {
            if (tjeter.getKodi().equals(burimi.getKodi())) {
                continue;
            }
            if (tjeter.getGjendja() != GjendjaRaportimit.AKTIV) {
                continue;
            }
            if (tjeter.getClass() == burimi.getClass()) {
                continue;
            }
            if (tjeter.getKategoria().getEmri().equalsIgnoreCase(burimi.getKategoria().getEmri())) {
                perputhjet.add(tjeter);
            }
        }
        return perputhjet;
    }

    public KerkesaPerKthim dergoKerkese(Banori kerkuesi, String kodiRaportimit, String deshmia) {
        if (kerkuesi == null) {
            throw new GabimGjeta("Duhet të jeni të kyçur.");
        }
        if (deshmia == null || deshmia.isBlank()) {
            throw new GabimGjeta("Dëshmia e kërkesës është e detyrueshme.");
        }
        Raportimi raportimi = raportimiIGateshem(kodiRaportimit);
        if (raportimi.getAutori().getKodi().equals(kerkuesi.getKodi())) {
            throw new GabimGjeta("Nuk dërgohet kërkesë për raportimin tuaj.");
        }
        if (raportimi.getGjendja() != GjendjaRaportimit.AKTIV) {
            throw new GabimGjeta("Raportimi nuk është aktiv.");
        }
        KerkesaPerKthim kerkesa = new KerkesaPerKthim(kerkuesi, raportimi, deshmia.trim());
        repository.ruaj(kerkesa);
        return kerkesa;
    }

    public void pranoKerkesen(Banori autoriIRaportimit, String kodiKerkeses) {
        KerkesaPerKthim kerkesa = kerkesaEAutoritetit(autoriIRaportimit, kodiKerkeses);
        kerkesa.setGjendja(GjendjaKerkeses.E_PRANUAR);
        raportimiFacade.mbyllRaportimin(kerkesa.getRaportimi().getKodi());
    }

    public void refuzoKerkesen(Banori autoriIRaportimit, String kodiKerkeses) {
        KerkesaPerKthim kerkesa = kerkesaEAutoritetit(autoriIRaportimit, kodiKerkeses);
        kerkesa.setGjendja(GjendjaKerkeses.E_REFUZUAR);
    }

    public List<KerkesaPerKthim> kerkesatEMia(Banori banori) {
        List<KerkesaPerKthim> lista = new ArrayList<>();
        for (KerkesaPerKthim kerkesa : repository.teGjitha()) {
            boolean eshteKerkues = kerkesa.getKerkuesi().getKodi().equals(banori.getKodi());
            boolean eshteAutor = kerkesa.getRaportimi().getAutori().getKodi().equals(banori.getKodi());
            if (eshteKerkues || eshteAutor) {
                lista.add(kerkesa);
            }
        }
        return lista;
    }

    private boolean strategjitePerputhen(Raportimi raportimi, Kerkimi kerkimi) {
        for (StrategjiaKerkimit strategjia : strategjite) {
            if (!strategjia.perputhet(raportimi, kerkimi)) {
                return false;
            }
        }
        return true;
    }

    private boolean llojiPerputhet(Raportimi raportimi, String lloji) {
        if (lloji.isBlank()) {
            return true;
        }
        if (lloji.equalsIgnoreCase("humbur")) {
            return raportimi instanceof RaportimIHumbur;
        }
        if (lloji.equalsIgnoreCase("gjetur")) {
            return raportimi instanceof RaportimIGjetur;
        }
        throw new GabimGjeta("Lloji duhet të jetë humbur ose gjetur.");
    }

    private Raportimi raportimiIGateshem(String kodi) {
        Raportimi raportimi = raportimiFacade.gjej(kodi);
        if (raportimi == null) {
            throw new GabimGjeta("Raportimi nuk u gjet.");
        }
        return raportimi;
    }

    private KerkesaPerKthim kerkesaEAutoritetit(Banori autori, String kodiKerkeses) {
        if (autori == null) {
            throw new GabimGjeta("Duhet të jeni të kyçur.");
        }
        if (kodiKerkeses == null || kodiKerkeses.isBlank()) {
            throw new GabimGjeta("Kodi i kërkesës mungon.");
        }
        KerkesaPerKthim kerkesa = repository.gjej(kodiKerkeses.trim());
        if (kerkesa == null) {
            throw new GabimGjeta("Kërkesa nuk u gjet.");
        }
        if (!kerkesa.getRaportimi().getAutori().getKodi().equals(autori.getKodi())) {
            throw new GabimGjeta("Vetëm autori i raportimit mund ta ndryshojë gjendjen e kërkesës.");
        }
        if (kerkesa.getGjendja() != GjendjaKerkeses.E_DERGUAR) {
            throw new GabimGjeta("Kërkesa është mbyllur.");
        }
        return kerkesa;
    }
}
