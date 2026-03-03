public class PrintOOPSBannerJoin {
    public static void main(String[] args) {

        // Each letter is 9 characters wide and 7 lines tall

        System.out.println(String.join(" ",
                "  *****  ",
                "  *****  ",
                " ******* ",
                " ******* "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *       "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *       "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " ******* ",
                "  *****  "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "       * "));

        System.out.println(String.join(" ",
                " *     * ",
                " *     * ",
                " *       ",
                "       * "));

        System.out.println(String.join(" ",
                "  *****  ",
                "  *****  ",
                " *       ",
                " ******* "));
    }
}