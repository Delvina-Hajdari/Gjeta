package business.kerkimi;

import business.raportimi.Raportimi;

public class KerkimSipasKategorise implements StrategjiaKerkimit {

    @Override
    public boolean perputhet(Raportimi raportimi, Kerkimi kerkimi) {
        if (kerkimi.getKategoria().isBlank()) {
            return true;
        }
        return raportimi.getKategoria().getEmri().equalsIgnoreCase(kerkimi.getKategoria());
    }
}