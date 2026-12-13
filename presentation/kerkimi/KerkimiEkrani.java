package presentation.kerkimi;

import business.kerkimi.KerkesaPerKthim;
import business.kerkimi.KerkimiService;
import business.perbashket.Banori;
import business.perbashket.GabimGjeta;
import business.raportimi.Raportimi;
import java.util.ArrayList;
import java.util.Scanner;

public class KerkimiEkrani {
    private KerkimiService sherbimi;
    private Scanner lexuesi;

    public KerkimiEkrani(KerkimiService sherbimi, Scanner lexuesi) {
        this.sherbimi = sherbimi;
        this.lexuesi = lexuesi;
    }

    public void hape(Banori banori) {
        boolean vazhdo = true;
        while (vazhdo) {
            System.out.println();
            System.out.println("Kërkimi dhe rikuperimi");
            System.out.println("1. Kërko sende");
            System.out.println("2. Sugjero përputhje");
            System.out.println("3. Dërgo kërkesë rikthimi");
            System.out.println("4. Prano kërkesën");
            System.out.println("5. Refuzo kërkesën");
            System.out.println("6. Shfaq kërkesat e mia");
            System.out.println("0. Kthehu");
            System.out.print("Zgjedhja: ");
            String zgjedhja = lexuesi.nextLine().trim();
            try {
                switch (zgjedhja) {
                    case "1":
                        kerko();
                        break;
                    case "2":
                        sugjero();
                        break;
                    case "3":
                        dergo(banori);
                        break;
                    case "4":
                        prano(banori);
                        break;
                    case "5":
                        refuzo(banori);
                        break;
                    case "6":
                        shfaq(banori);
                        break;
                    case "0":
                        vazhdo = false;
                        break;
                    default:
                        System.out.println("Zgjedhje e panjohur.");
                }
            } catch (GabimGjeta gabimi) {
                System.out.println("Gabim: " + gabimi.getMessage());
            } catch (RuntimeException gabimi) {
                System.out.println("Gabim: të dhënat nuk janë në formatin e duhur.");
            }
        }
    }

    private void kerko() {
        System.out.print("Emri (bosh nëse s'ka): ");
        String emri = lexuesi.nextLine();
        System.out.print("Kategoria (bosh nëse s'ka): ");
        String kategoria = lexuesi.nextLine();
        System.out.print("Vendndodhja (bosh nëse s'ka): ");
        String vendi = lexuesi.nextLine();
        System.out.print("Lloji humbur/gjetur (bosh për të dyja): ");
        // shkronjat e vogla, sepse shërbimi përdor equals
        String lloji = lexuesi.nextLine().trim().toLowerCase();
        ArrayList<Raportimi> rezultati = sherbimi.kerko(emri, kategoria, vendi, lloji);
        if (rezultati.isEmpty()) {
            System.out.println("Nuk u gjet asnjë raportim aktiv.");
            return;
        }
        for (Raportimi r : rezultati) {
            System.out.println(r);
        }
    }

    private void sugjero() {
        System.out.print("Kodi i raportimit: ");
        String kodi = lexuesi.nextLine();
        ArrayList<Raportimi> perputhjet = sherbimi.sugjeroPerputhje(kodi);
        if (perputhjet.isEmpty()) {
            System.out.println("Nuk ka përputhje të së njëjtës kategori.");
            return;
        }
        for (Raportimi r : perputhjet) {
            System.out.println(r);
        }
    }

    private void dergo(Banori banori) {
        System.out.print("Kodi i raportimit: ");
        String kodi = lexuesi.nextLine();
        System.out.print("Dëshmia: ");
        String deshmia = lexuesi.nextLine();
        System.out.println("U dërgua " + sherbimi.dergoKerkese(banori, kodi, deshmia));
    }

    private void prano(Banori banori) {
        System.out.print("Kodi i kërkesës: ");
        sherbimi.pranoKerkesen(banori, lexuesi.nextLine());
        System.out.println("Kërkesa u pranua dhe raportimi u mbyll.");
    }

    private void refuzo(Banori banori) {
        System.out.print("Kodi i kërkesës: ");
        sherbimi.refuzoKerkesen(banori, lexuesi.nextLine());
        System.out.println("Kërkesa u refuzua.");
    }

    private void shfaq(Banori banori) {
        ArrayList<KerkesaPerKthim> kerkesat = sherbimi.kerkesatEMia(banori);
        for (KerkesaPerKthim k : kerkesat) {
            System.out.println(k + " | " + k.getDeshmiaKthimit());
        }
    }
}
