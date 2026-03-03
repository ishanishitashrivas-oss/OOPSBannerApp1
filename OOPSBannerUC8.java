import java.util.HashMap;
import java.util.Map;

public class OOPSBannerUC8 {

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = initializePatternMap();

        String word = "OOPS";
        int rows = 5;

        for (int i = 0; i < rows; i++) {

            StringBuilder lineBuilder = new StringBuilder();

            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    lineBuilder.append(pattern[i]).append(" ");
                }
            }

            System.out.println(lineBuilder);
        }
    }

    private static Map<Character, String[]> initializePatternMap() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                "OOOO",
                "O  O",
                "O  O",
                "O  O",
                "OOOO"
        });

        map.put('P', new String[]{
                "PPPP",
                "P   P",
                "PPPP",
                "P",
                "P"
        });

        map.put('S', new String[]{
                "SSSS",
                "S",
                "SSSS",
                "   S",
                "SSSS"
        });

        return map;
    }
}