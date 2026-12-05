package business.perbashket;

public final class Konfigurimi {

    public static final String LAGJJA = "Arbëria";
    public static final String QYTETI = "Prishtinë";

    private Konfigurimi() {
    }

    public static void kontrolloLagjen(String lagjia) {
        if (lagjia == null || !LAGJJA.equalsIgnoreCase(lagjia.trim())) {
            throw new GabimGjeta(
                    "Vendndodhja duhet të jetë brenda lagjes " + LAGJJA + " në " + QYTETI + ".");
        }
    }
}