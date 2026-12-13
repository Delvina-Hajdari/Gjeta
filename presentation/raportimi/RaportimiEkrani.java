package presentation.raportimi;
import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import business.raportimi.GjendjaRaportimit;
import business.raportimi.RaportimiService;
import java.time.LocalDate;
import java.util.Scanner;

public class RaportimiEkrani {
    private final RaportimiService sherbimi;
    private final Scanner lexuesi;

    public RaportimiEkrani(RaportimiService sherbimi, Scanner lexuesi) {
        this.sherbimi = sherbimi;
        this.lexuesi = lexuesi;
    }

    private String lexo(String pyetja) {
        System.out.print(pyetja);
        return lexuesi.nextLine();
    }

    private void shfaqMenyne() {
        System.out.println();
        System.out.println("Raportimi i sendeve");
        System.out.println("1. Kategori e re");
        System.out.println("2. Vendndodhje e re");
        System.out.println("3. Raporto send të humbur");
        System.out.println("4. Raporto send të gjetur");
        System.out.println("5. Përditëso përshkrimin");
        System.out.println("6. Ndrysho gjendjen");
        System.out.println("7. Bashkëngjit foto");
        System.out.println("8. Shfaq raportimet");
        System.out.println("0. Kthehu");
    }

    public void hape(Banori banori) {
        boolean vazhdo = true;
        while (vazhdo) {
            shfaqMenyne();
            String zgjedhja = lexo("Zgjedhja: ").trim();
            try {
                if (zgjedhja.equals("1")) {
                    shtoKategori();
                } else if (zgjedhja.equals("2")) {
                    shtoVend();
                } else if (zgjedhja.equals("3")) {
                    krijo(banori, true);
                } else if (zgjedhja.equals("4")) {
                    krijo(banori, false);
                } else if (zgjedhja.equals("5")) {
                    perditeso(banori);
                } else if (zgjedhja.equals("6")) {
                    gjendja(banori);
                } else if (zgjedhja.equals("7")) {
                    foto(banori);
                } else if (zgjedhja.equals("8")) {
                    shfaq();
                } else if (zgjedhja.equals("0")) {
                    vazhdo = false;
                } else {
                    System.out.println("Zgjedhje e panjohur.");
                }
            } catch (GabimGjeta gabimi) {
                System.out.println("Gabim: " + gabimi.getMessage());
            } catch (RuntimeException gabimi) {
                System.out.println("Gabim: të dhënat nuk janë në formatin e duhur.");
            }
        }
    }

    private void shtoKategori() {
        String emri = lexo("Emri: ");
        String pershkrimi = lexo("Përshkrimi: ");
        sherbimi.shtoKategori(emri, pershkrimi);
        System.out.println("Kategoria u ruajt.");
    }

    private void shtoVend() {
        String adresa = lexo("Adresa brenda lagjes: ");
        String pershkrimi = lexo("Përshkrimi: ");
        sherbimi.shtoVendndodhje(adresa, pershkrimi);
        System.out.println("Vendndodhja u ruajt.");
    }

    private void krijo(Banori banori, boolean iHumbur) {
        String titulli = lexo("Emri i sendit: ");
        String pershkrimi = lexo("Përshkrimi: ");
        String kategoria = lexo("Kategoria: ");
        String adresa = lexo("Adresa: ");
        LocalDate data = LocalDate.parse(lexo("Data (VVVV-MM-DD): ").trim());

        if (iHumbur) {
            System.out.println("U krijua " + sherbimi.krijoTeHumbur(
                    banori, titulli, pershkrimi, kategoria, adresa, data));
        } 
        else {
            System.out.println("U krijua " + sherbimi.krijoTeGjetur(banori, titulli, pershkrimi, kategoria, adresa, data));
        }
    }

    private void perditeso(Banori banori) {
        String kodi = lexo("Kodi i raportimit: ");
        String pershkrimi = lexo("Përshkrimi i ri: ");
        sherbimi.perditesoPershkrimin(banori, kodi, pershkrimi);
        System.out.println("Përshkrimi u përditësua.");
    }

    private void gjendja(Banori banori) {
        String kodi = lexo("Kodi i raportimit: ");
        String teksti = lexo("Gjendja (AKTIV ose I_MBYLLUR): ").trim();
        GjendjaRaportimit gjendja = GjendjaRaportimit.valueOf(teksti);
        sherbimi.ndryshoGjendjen(banori, kodi, gjendja);
        System.out.println("Gjendja u ndryshua.");
    }

    private void foto(Banori banori) {
        String kodi = lexo("Kodi i raportimit: ");
        String emri = lexo("Emri i fotos: ");
        sherbimi.bashkangjitFoto(banori, kodi, emri);
        System.out.println("Fotografia u bashkëngjit.");
    }

    private void shfaq() {
        for (Object k : sherbimi.kategorite()) {
            System.out.println("Kategori: " + k);
        }
        for (Object v : sherbimi.vendndodhjet()) {
            System.out.println("Vend: " + v);
        }
        for (Object r : sherbimi.kerkoTeGjitha()) {
            System.out.println(r);
        }
    }
}
