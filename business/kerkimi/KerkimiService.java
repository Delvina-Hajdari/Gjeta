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

public class KerkimiService {

    private RaportimiFacade raportimiFacade;

    private KerkesaRepository repository;

    private ArrayList<StrategjiaKerkimit> strategjite = new ArrayList<>();

    public KerkimiService(RaportimiFacade raportimiFacade, KerkesaRepository repository) {
        this.raportimiFacade = raportimiFacade;
        this.repository = repository;
        strategjite.add(new KerkimSipasEmrit());
        strategjite.add(new KerkimSipasKategorise());
        strategjite.add(new KerkimSipasVendndodhjes());
    }

    public ArrayList<Raportimi> kerko(String emri, String kategoria, String vendndodhja, String lloji) {
        Kerkimi kerkimi = new Kerkimi(emri, kategoria, vendndodhja, lloji);
        ArrayList<Raportimi> rezultati = new ArrayList<>();
        for (Raportimi raportimi : raportimiFacade.kerkoTeGjitha()) {
            if (raportimi.getGjendja() == GjendjaRaportimit.AKTIV && llojiPerputhet(raportimi, kerkimi.getLloji())
                    && strategjitePerputhen(raportimi, kerkimi)) {
                rezultati.add(raportimi);
            }
        }
        return rezultati;
    }

    public ArrayList<Raportimi> sugjeroPerputhje(String kodiRaportimit) {
        Raportimi burimi = raportimiIGateshem(kodiRaportimit);
        ArrayList<Raportimi> perputhjet = new ArrayList<>();
        for (Raportimi tjeter : raportimiFacade.kerkoTeGjitha()) {
            boolean eshteIPaster = !tjeter.getKodi().equals(burimi.getKodi());
            boolean eshteAktiv = tjeter.getGjendja() == GjendjaRaportimit.AKTIV;
            boolean kategoriaInjejte = tjeter.getKategoria().getEmri().equals(burimi.getKategoria().getEmri());

            boolean llojiTjeter = false;
            if (burimi instanceof RaportimIHumbur && tjeter instanceof RaportimIGjetur) {
                llojiTjeter = true;
            }
            if (burimi instanceof RaportimIGjetur && tjeter instanceof RaportimIHumbur) {
                llojiTjeter = true;
            }

            if (eshteIPaster && eshteAktiv && llojiTjeter && kategoriaInjejte) {
                perputhjet.add(tjeter);
            }
        }
        return perputhjet;
    }

    public KerkesaPerKthim dergoKerkese(Banori kerkuesi, String kodiRaportimit, String deshmia) {
        if (kerkuesi == null) {
            throw new GabimGjeta("Duhet të jeni të kyçur.");
        }
        if (deshmia == null || deshmia.trim().equals("")) {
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
        if (kerkesa.getRaportimi().getGjendja() != GjendjaRaportimit.AKTIV) {
            throw new GabimGjeta("Raportimi nuk është aktiv.");
        }
        kerkesa.setGjendja(GjendjaKerkeses.E_PRANUAR);
        raportimiFacade.mbyllRaportimin(kerkesa.getRaportimi().getKodi());
    }

    public void refuzoKerkesen(Banori autoriIRaportimit, String kodiKerkeses) {
        KerkesaPerKthim kerkesa = kerkesaEAutoritetit(autoriIRaportimit, kodiKerkeses);
        kerkesa.setGjendja(GjendjaKerkeses.E_REFUZUAR);
    }

    public ArrayList<KerkesaPerKthim> kerkesatEMia(Banori banori) {
        ArrayList<KerkesaPerKthim> lista = new ArrayList<>();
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
        if (lloji.equalsIgnoreCase("")) {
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
        if (kodiKerkeses == null || kodiKerkeses.trim().equals("")) {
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