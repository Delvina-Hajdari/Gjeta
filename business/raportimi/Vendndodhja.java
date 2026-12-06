package business.raportimi;
    public class Vendndodhja {
        private final String lagjia;
        private final String adresa;
        private final String pershkrimi;

        public Vendndodhja(String lagjia, String adresa, String pershkrimi) {
            this.lagjia = lagjia;
            this.adresa = adresa;
            this.pershkrimi = pershkrimi;
        }

        public String getLagjia() {
            return lagjia;
        }

        public String getAdresa() {
            return adresa;
        }

        public String getPershkrimi() {
            return pershkrimi;
        }

        @Override
        public String toString() {
            return adresa + ", " + lagjia;
        }
    }
