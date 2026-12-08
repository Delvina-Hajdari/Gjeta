package business.kerkimi;

import business.raportimi.Raportimi;

public class KerkimSipasEmrit implements StrategjiaKerkimit {

    @Override
    public boolean perputhet(Raportimi raportimi, Kerkimi kerkimi) {
        if (kerkimi.getEmri().isBlank()) {
            return true;
        }
        return raportimi.getTitulli().toLowerCase().contains(kerkimi.getEmri().toLowerCase());
    }
}