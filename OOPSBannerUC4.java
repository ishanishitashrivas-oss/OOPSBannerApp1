public class OOPSBannerUC4 {

    public static void main(String[] args) {

        printBanner();
    }

    public static void printBanner() {

        // Create array to store banner lines
        String[] banner = {

                String.join(" ", "OOOO", "PPPP", "SSSS", "SSSS"),
                String.join(" ", "O  O", "P   P", "S", "S"),
                String.join(" ", "O  O", "PPPP", "SSSS", "SSSS"),
                String.join(" ", "O  O", "P", "   S", "   S"),
                String.join(" ", "OOOO", "P", "SSSS", "SSSS")
        };

        // Enhanced for loop to print
        for (String line : banner) {
            System.out.println(line);
        }
    }
}