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

        Scanner scanner = new Scanner(System.in);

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

        System.out.println("1 - Search for a package");
        System.out.println("2 - Check for updates");
        System.out.println("3 - Show installed packages");
        System.out.println("4 - Find unused packages");
        System.out.println("5 - Clean cache");
        System.out.println("6 - Show package info"); 
        System.out.print("Choose command: "); 
        String command = scanner.nextLine();

        handler.handle(command);
    }
}
