public class PrintOOPSBannerFunctions {

    // Helper method to build 'O' pattern
    private static String[] buildO() {
        return new String[] {
            "  *****  ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            " *     * ",
            "  *****  "
        };
    }

    // Helper method to build 'P' pattern
    private static String[] buildP() {
        return new String[] {
            " ******* ",
            " *     * ",
            " *     * ",
            " ******* ",
            " *       ",
            " *       ",
            " *       "
        };
    }

    // Helper method to build 'S' pattern
    private static String[] buildS() {
        return new String[] {
            " ******* ",
            " *       ",
            " *       ",
            " ******* ",
            "       * ",
            "       * ",
            " ******* "
        };
    }

    public static void main(String[] args) {

        // Create banner array using helper methods
        String[][] letters = { buildO(), buildO(), buildP(), buildS() };

        // Print the banner line by line
        for (int i = 0; i < 7; i++) { // 7 lines per letter
            for (String[] letter : letters) {
                System.out.print(letter[i] + " ");
            }
            System.out.println();
        }
    }
}