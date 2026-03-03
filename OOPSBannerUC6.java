public class OOPSBannerUC6 {

    public static void main(String[] args) {

        String[] o = buildO();
        String[] p = buildP();
        String[] s = buildS();

        // Since banner has 5 rows
        for (int i = 0; i < o.length; i++) {
            String line = String.join(" ", o[i], p[i], s[i], s[i]);
            System.out.println(line);
        }
    }

    // Helper method for letter O
    public static String[] buildO() {
        return new String[]{
                "OOOO",
                "O  O",
                "O  O",
                "O  O",
                "OOOO"
        };
    }

    // Helper method for letter P
    public static String[] buildP() {
        return new String[]{
                "PPPP",
                "P   P",
                "PPPP",
                "P",
                "P"
        };
    }

    // Helper method for letter S
    public static String[] buildS() {
        return new String[]{
                "SSSS",
                "S",
                "SSSS",
                "   S",
                "SSSS"
        };
    }
}