import java.util.HashMap;
import java.util.Map;

class BannerCharacter {
    private String[] pattern;

    public BannerCharacter(String[] pattern) {
        this.pattern = pattern;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class PrintOOPSBannerMap {

    // Method to initialize the character patterns
    private static Map<Character, BannerCharacter> initializePatterns() {
        Map<Character, BannerCharacter> patterns = new HashMap<>();

        patterns.put('O', new BannerCharacter(new String[]{
            "  *****  ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            "  *****  "
        }));

        patterns.put('P', new BannerCharacter(new String[]{
            " ******* ",
            " *     * ",
            " *     * ",
            " ******* ",
            " *       ",
            " *       ",
            " *       "
        }));

        patterns.put('S', new BannerCharacter(new String[]{
            " ******* ",
            " *       ",
            " *       ",
            " ******* ",
            "       * ",
            "       * ",
            " ******* "
        }));

        return patterns;
    }

    // Method to render a word using the character map
    private static void renderWord(String word, Map<Character, BannerCharacter> patterns) {
        int rows = 7;
        for (int i = 0; i < rows; i++) {
            for (char c : word.toCharArray()) {
                BannerCharacter bc = patterns.get(c);
                System.out.print(bc.getPattern()[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Map<Character, BannerCharacter> patterns = initializePatterns();
        String word = "OOPS";
        renderWord(word, patterns);
    }
}