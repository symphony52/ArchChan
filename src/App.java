import java.util.Scanner;

import command.CheckUpdate;
import command.CleanCache;
import command.FindUnusedPackages;
import command.ShowPackageInfo;
import command.SearchPackage;
import command.ShowInstalledPackage;
import service.PacmanService;

public class App {

    public static void main(String[] args) throws Exception {

        try (Scanner scanner = new Scanner(System.in)) {
            PacmanService pacmanService = new PacmanService();

            SearchPackage searchPackage = new SearchPackage(pacmanService);
            CheckUpdate checkUpdate = new CheckUpdate(pacmanService);
            CleanCache cleanCache = new CleanCache(pacmanService);
            FindUnusedPackages findUnusedPackages =
                    new FindUnusedPackages(pacmanService);
            ShowPackageInfo showPackageInfo =
                    new ShowPackageInfo(pacmanService);
            ShowInstalledPackage showInstalledPackage =
                    new ShowInstalledPackage(pacmanService);

            CommandHandler handler = new CommandHandler(
                    searchPackage,
                    checkUpdate,
                    cleanCache,
                    findUnusedPackages,
                    showPackageInfo,
                    showInstalledPackage,
                    scanner
            );

            TerminalUi.printBanner();

            while (true) {
                TerminalUi.printMenu();
                String input = scanner.nextLine().trim();

                if (input.equals("0") || input.equalsIgnoreCase("q")) {
                    TerminalUi.printSuccess("Bye.");
                    break;
                }

                try {
                    handler.handle(Integer.parseInt(input));
                } catch (NumberFormatException e) {
                    TerminalUi.printWarning("Enter a number from the menu.");
                }
            }
        }
    }
}
