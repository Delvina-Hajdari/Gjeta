package business.kerkimi;

import business.raportimi.Raportimi;

public class KerkimSipasVendndodhjes implements StrategjiaKerkimit {

    @Override
    public boolean perputhet(Raportimi raportimi, Kerkimi kerkimi) {
        if (kerkimi.getVendndodhja().isBlank()) {
            return true;
        }
        String vlere = kerkimi.getVendndodhja().toLowerCase();
        String adresa = raportimi.getVendndodhja().getAdresa().toLowerCase();
        String pershkrimi = raportimi.getVendndodhja().getPershkrimi().toLowerCase();
        return adresa.contains(vlere) || pershkrimi.contains(vlere);
    }
}