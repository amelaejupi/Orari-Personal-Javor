public class OrariJavor {
    private String[] ditet = {
        "E Hene", "E Marte", "E Merkure", "E Enjte", "E Premte", "E Shtune", "E Diele"
    };
    private String[][] orari;

    public OrariJavor() {
        orari = new String[7][3];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 3; j++) {
                orari[i][j] = "E lire";
            }
        }
    }
    public void vendosAktivitet(int ditaIndex, int kohaIndex, String aktiviteti) {
        if (ditaIndex >= 0 && ditaIndex < 7 && kohaIndex >= 0 && kohaIndex < 3) {
            orari[ditaIndex][kohaIndex] = aktiviteti;
        } else {
            System.out.println("Gabim: Indeksi i dites ose kohes nuk eshte i vlefshem!");
        }
    }
    public void shfaqOrarin() {
        String[] periudhat = {"Mengjes", "Pasdite", "Mbremje"};
        
        System.out.println("=========================================");
        System.out.println("          ORARI PERSONAL JAVOR           ");
        System.out.println("=========================================");

        for (int i = 0; i < ditet.length; i++) {
            System.out.println("\n" + ditet[i] + ":");
            for (int j = 0; j < orari[i].length; j++) {
                System.out.println("  - " + periudhat[j] + ": " + orari[i][j]);
            }
        }
      public static void main(String[] args) {
        OrariJavor orariIm = new OrariJavor();

        orariIm.vendosAktivitet(0, 0, "Mesimi");    // E Hene, Mengjes
        orariIm.vendosAktivitet(0, 1, "Pushimi");   // E Hene, Pasdite
        orariIm.vendosAktivitet(0, 2, "Argetimi");  // E Hene, Mbremje

        orariIm.vendosAktivitet(2, 0, "Mesimi");    // E Merkure, Mengjes
        orariIm.vendosAktivitet(2, 2, "Pushimi");   // E Merkure, Mbremje

        orariIm.vendosAktivitet(4, 1, "Mesimi");    // E Premte, Pasdite
        orariIm.vendosAktivitet(4, 2, "Argetimi");  // E Premte, Mbremje

        orariIm.vendosAktivitet(6, 0, "Pushimi");   // E Diele, Mengjes

        orariIm.shfaqOrarin();
    }
    }
