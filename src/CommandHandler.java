import java.io.IOException;
import java.util.Scanner;

import command.CheckUpdate;
import command.CleanCache;
import command.FindUnusedPackages;
import command.ShowPackageInfo;
import command.SearchPackage;
import command.ShowInstalledPackage;

public class CommandHandler {

    private SearchPackage searchPackage;
    private CheckUpdate checkUpdate;
    private CleanCache cleanCache;
    private FindUnusedPackages findUnusedPackages;
    private ShowPackageInfo showPackageInfo;
    private ShowInstalledPackage showInstalledPackage;

    private Scanner scanner;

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

    public void handle(String command) {

        switch (command) {

            case "1 - Search":
                System.out.print("Enter package name: ");
                String packageName = scanner.nextLine();
                printResult(searchPackage.searchPackages(packageName));
                break;

            case "":
                try {
                    printResult(checkUpdate.CheckUpdates());
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
                break;

            case "3 - ShowInstalledPackages":
               
                    printResult(showInstalledPackage.ShowInstalledPackages());
             
                break;

            case "4 - FindUnusedPackages":
               
                    printResult(findUnusedPackages.FindUnusedPackages());
            
                break;

            case "5 - CleanCache":
              
                    cleanCache.CleanCache();
        
                break;

            case "6 - PackageInfo":
                System.out.print("Enter package name: ");
                String infoPackageName = scanner.nextLine();
                printResult(showPackageInfo.showPackageInfo(infoPackageName));
                break;

            default:
                System.out.println("Invalid command");
        }
    }

    private void printResult(java.util.List<String> result) {
        for (String line : result) {
            System.out.println(line);
        }
    }
}
