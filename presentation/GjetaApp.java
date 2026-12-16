package presentation;

import business.kerkimi.KerkimiService;
import business.perbashket.GabimGjeta;
import business.perbashket.Konfigurimi;
import business.raportimi.RaportimiService;
import data.kerkimi.KerkesaRepository;
import data.perbashket.BanoriRepository;
import data.raportimi.RaportimiRepository;
import presentation.kerkimi.KerkimiEkrani;
import presentation.raportimi.RaportimiEkrani;
import java.util.Scanner;

public class GjetaApp {
    public static void main(String[] args) {
        BanoriRepository banoret = new BanoriRepository();
        RaportimiRepository raportimet = new RaportimiRepository();
        KerkesaRepository kerkesat = new KerkesaRepository();
        Autentifikimi autentifikimi = new Autentifikimi(banoret);
        RaportimiService raportimiService = new RaportimiService(raportimet);
        KerkimiService kerkimiService = new KerkimiService(raportimiService, kerkesat);

        Scanner lexuesi = new Scanner(System.in);
        RaportimiEkrani raportimiEkrani = new RaportimiEkrani(raportimiService, lexuesi);
        KerkimiEkrani kerkimiEkrani = new KerkimiEkrani(kerkimiService, lexuesi);

        System.out.println("GJETA — sende të humbura dhe të gjetura");
        System.out.println("Lagjja " + Konfigurimi.LAGJJA + ", " + Konfigurimi.QYTETI);

        boolean vazhdo = true;
        while (vazhdo) {
            System.out.println();
            System.out.println("1. Regjistrohu");
            System.out.println("2. Hyr");
            System.out.println("3. Moduli i raportimit");
            System.out.println("4. Moduli i kërkimit");
            System.out.println("0. Dalje");
            System.out.print("Zgjedhja: ");
            String zgjedhja = lexuesi.nextLine().trim();
                try {
                switch (zgjedhja) {
                    case "1":
                        regjistro(autentifikimi, lexuesi);
                        break;
                    case "2":
                        hyr(autentifikimi, lexuesi);
                        break;
                    case "3":
                        raportimiEkrani.hape(autentifikimi.aktual());
                        break;
                    case "4":
                        kerkimiEkrani.hape(autentifikimi.aktual());
                        break;
                    case "0":
                        vazhdo = false;
                        break;
                    default:
                        System.out.println("Zgjedhje e panjohur.");
                        break;
                }
            } catch (GabimGjeta gabimi) {
                System.out.println("Gabim: " + gabimi.getMessage());
            }
        }
    }

    private static void regjistro(Autentifikimi autentifikimi, Scanner lexuesi) {
        System.out.print("Emri: ");
        String emri = lexuesi.nextLine();
        System.out.print("Mbiemri: ");
        String mbiemri = lexuesi.nextLine();
        System.out.print("Email: ");
        String email = lexuesi.nextLine();
        System.out.print("Telefoni: ");
        String telefoni = lexuesi.nextLine();
        System.out.println("U regjistrua " + autentifikimi.regjistro(emri, mbiemri, email, telefoni));
    }

    private static void hyr(Autentifikimi autentifikimi, Scanner lexuesi) {
        System.out.print("Email: ");
        System.out.println("Mirë se erdhe, " + autentifikimi.hyr(lexuesi.nextLine()));
    }
}
