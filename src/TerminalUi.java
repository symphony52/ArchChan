import java.util.List;

public class TerminalUi {

    private static final String RESET = "\033[0m";
    private static final String BOLD = "\033[1m";
    private static final String DIM = "\033[2m";
    private static final String CYAN = "\033[36m";
    private static final String MAGENTA = "\033[35m";
    private static final String GREEN = "\033[32m";
    private static final String YELLOW = "\033[33m";
    private static final String RED = "\033[31m";

    public static void printBanner() {
        System.out.println();
        System.out.println(MAGENTA + "   /\\_/\\\\      " + CYAN + BOLD + "Arch Package Tracker" + RESET);
        System.out.println(MAGENTA + "  ( o.o )     " + DIM + "pacman + yay terminal helper" + RESET);
        System.out.println(MAGENTA + "   > ^ <      " + GREEN + "Arch-chan is watching updates" + RESET);
        System.out.println(CYAN + "---------------------------------------------" + RESET);
    }

    public static void printMenu() {
        System.out.println();
        System.out.println(BOLD + "Choose command" + RESET);
        System.out.println(CYAN + " 1" + RESET + "  Search for a package");
        System.out.println(CYAN + " 2" + RESET + "  Check for updates");
        System.out.println(CYAN + " 3" + RESET + "  Show installed packages");
        System.out.println(CYAN + " 4" + RESET + "  Find unused packages");
        System.out.println(CYAN + " 5" + RESET + "  Clean cache");
        System.out.println(CYAN + " 6" + RESET + "  Show package info");
        System.out.println(CYAN + " 7" + RESET + "  Install all updates");
        System.out.println(CYAN + " 0" + RESET + "  Exit");
        System.out.print(MAGENTA + "arch> " + RESET);
    }

    public static void printSection(String title) {
        System.out.println();
        System.out.println(CYAN + BOLD + title + RESET);
        System.out.println(CYAN + "---------------------------------------------" + RESET);
    }

    public static void printResult(List<String> result) {
        if (result == null || result.isEmpty()) {
            printWarning("No output.");
            return;
        }

        for (String line : result) {
            if (line.startsWith("ERROR:")) {
                printError(line);
            } else if (line.startsWith("WARN:")) {
                printWarning(line.substring(5).trim());
            } else if (line.endsWith("updates:")) {
                System.out.println(MAGENTA + BOLD + line + RESET);
            } else {
                System.out.println(line);
            }
        }
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + message + RESET);
    }
}
