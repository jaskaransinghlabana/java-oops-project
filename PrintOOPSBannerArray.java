public class PrintOOPSBannerArray {
    public static void main(String[] args) {

        // Store all banner lines in a String array
        String[] banner = {
            String.join(" ",
                "  *****  ",
                "  *****  ",
                " ******* ",
                " ******* "),
            String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *       "),
            String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *       "),
            String.join(" ",
                " *     * ",
                " *     * ",
                " ******* ",
                "  *****  "),
            String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "       * "),
            String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "       * "),
            String.join(" ",
                "  *****  ",
                "  *****  ",
                " *       ",
                " ******* ")
        };

        // Use a for-each loop to print each line
        for (String line : banner) {
            System.out.println(line);
        }
    }
}