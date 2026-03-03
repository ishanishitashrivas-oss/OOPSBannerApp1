public class OOPSBannerUC5 {

    public static void main(String[] args) {

        String[] banner = {
                String.join(" ", "OOOO", "PPPP", "SSSS", "SSSS"),
                String.join(" ", "O  O", "P   P", "S", "S"),
                String.join(" ", "O  O", "PPPP", "SSSS", "SSSS"),
                String.join(" ", "O  O", "P", "   S", "   S"),
                String.join(" ", "OOOO", "P", "SSSS", "SSSS")
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}