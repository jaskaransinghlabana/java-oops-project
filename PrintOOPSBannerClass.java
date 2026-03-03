import java.util.HashMap;
import java.util.Map;

class CharacterPattern {
    private char character;
    private String[] pattern;

    public CharacterPattern(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class PrintOOPSBannerClass {
    public static void main(String[] args) {

        // Store character patterns in a map
        Map<Character, CharacterPattern> patterns = new HashMap<>();
        patterns.put('O', new CharacterPattern('O', new String[]{
            "  *****  ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            "  *****  "
        }));
        patterns.put('P', new CharacterPattern('P', new String[]{
            " ******* ",
            " *     * ",
            " *     * ",
            " ******* ",
            " *       ",
            " *       ",
            " *       "
        }));
        patterns.put('S', new CharacterPattern('S', new String[]{
            " ******* ",
            " *       ",
            " *       ",
            " ******* ",
            "       * ",
            "       * ",
            " ******* "
        }));

        // Word to display
        char[] word = {'O', 'O', 'P', 'S'};

        // Print banner line by line
        for (int i = 0; i < 7; i++) { // 7 lines per character
            for (char c : word) {
                System.out.print(patterns.get(c).getPattern()[i] + " ");
            }
            System.out.println();
        }
    }
}