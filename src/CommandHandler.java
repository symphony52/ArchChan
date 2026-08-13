import java.io.IOException;
import java.util.Scanner;

import command.CheckUpdate;
import command.CleanCache;
import command.FindUnusedPackages;
import command.ShowPackageInfo;
import command.SearchPackage;
import command.ShowInstalledPackage;

public class CommandHandler {

    private final SearchPackage searchPackage;
    private final CheckUpdate checkUpdate;
    private final CleanCache cleanCache;
    private final FindUnusedPackages findUnusedPackages;
    private final ShowPackageInfo showPackageInfo;
    private final ShowInstalledPackage showInstalledPackage;

    private final Scanner scanner;

    public CommandHandler(
            SearchPackage searchPackage,
            CheckUpdate checkUpdate,
            CleanCache cleanCache,
            FindUnusedPackages findUnusedPackages,
            ShowPackageInfo showPackageInfo,
            ShowInstalledPackage showInstalledPackage,
            Scanner scanner
    ) {
        this.searchPackage = searchPackage;
        this.checkUpdate = checkUpdate;
        this.cleanCache = cleanCache;
        this.findUnusedPackages = findUnusedPackages;
        this.showPackageInfo = showPackageInfo;
        this.showInstalledPackage = showInstalledPackage;
        this.scanner = scanner;
    }

    public void handle(int command) {

        try {
            switch (command) {

                case 1:
                    String packageName = readPackageName();
                    if (!packageName.isEmpty()) {
                        TerminalUi.printSection("Search results");
                        TerminalUi.printResult(searchPackage.searchPackages(packageName));
                    }
                    break;

                case 2:
                    TerminalUi.printSection("Available updates");
                    TerminalUi.printResult(checkUpdate.CheckUpdates());
                    break;

                case 3:
                    TerminalUi.printSection("Installed packages");
                    TerminalUi.printResult(showInstalledPackage.ShowInstalledPackages());
                    break;

                case 4:
                    TerminalUi.printSection("Unused packages");
                    TerminalUi.printResult(findUnusedPackages.FindUnusedPackages());
                    break;

                case 5:
                    TerminalUi.printSection("Clean cache");
                    cleanCache.CleanCache();
                    TerminalUi.printSuccess("Cache command finished.");
                    break;

                case 6:
                    String infoPackageName = readPackageName();
                    if (!infoPackageName.isEmpty()) {
                        TerminalUi.printSection("Package info");
                        TerminalUi.printResult(showPackageInfo.showPackageInfo(infoPackageName));
                    }
                    break;

                case 7:
                    TerminalUi.printSection("Install all updates");
                    checkUpdate.InstallAllUpdates();
                    TerminalUi.printSuccess("Update command finished.");
                    break;

                default:
                    TerminalUi.printWarning("Invalid command.");
            }
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            TerminalUi.printError("ERROR: Command was interrupted: " + e.getMessage());
        } catch (RuntimeException e) {
            TerminalUi.printError("ERROR: " + e.getMessage());
        }
    }

    private String readPackageName() {
        System.out.print("Enter package name: ");
        String packageName = scanner.nextLine().trim();

        if (packageName.isEmpty()) {
            TerminalUi.printWarning("Package name cannot be empty.");
        }

        return packageName;
    }
}
