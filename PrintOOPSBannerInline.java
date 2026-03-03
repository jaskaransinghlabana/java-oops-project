public class PrintOOPSBannerInline {
    public static void main(String[] args) {

        // Inline declaration and initialization of banner lines array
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

        // Print each line using a for-each loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}