package service;

import java.io.IOException;
import java.util.List;
import Unix.PacmanCheckUpdate;
import Unix.PacmanCleanCacheComand;
import Unix.PacmanFindUnusedPackagesComand;
import Unix.PacmanSearchComand;
import Unix.PacmanPackageInfoComand;
import Unix.PacmanInstallAllUpdates;
import Unix.PacmanShowInstalledPackage;
import Unix.PacmanShowPackagesInfoComand;
import Unix.YayCheckUpdate;
import Unix.YayInstallAllUpdates;
import Unix.CommandExecutor;

public class PacmanService implements Service  {

    private CommandExecutor executor = new CommandExecutor();

    public List<String> checkUpdate() throws IOException, InterruptedException {
        ensureCommandAvailable("pacman");

        List<String> updates = executor.executeCommand(new PacmanCheckUpdate());

        if (executor.isCommandAvailable("yay")) {
            List<String> aurUpdates = executor.executeCommand(new YayCheckUpdate());
            if (!aurUpdates.isEmpty()) {
                updates.add("AUR updates:");
                updates.addAll(aurUpdates);
            }
            if (updates.isEmpty()) {
                updates.add("No updates found.");
            }
        } else {
            if (updates.isEmpty()) {
                updates.add("No repo updates found.");
            }
            updates.add("WARN: yay is not installed; AUR updates were skipped.");
        }

        return updates;
       
    }

    public List<String> findUnusedPackages() {
        try {
            ensureCommandAvailable("pacman");
            return executor.executeCommand(new PacmanFindUnusedPackagesComand());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public List<String> searchPackages(String packageName) throws IOException, InterruptedException {
        ensureCommandAvailable("pacman");
        return executor.executeCommand(new PacmanSearchComand(packageName));
    }
    public List<String> showInstalledPackages() {
       try {
           ensureCommandAvailable("pacman");
           return executor.executeCommand(new PacmanShowInstalledPackage());
       } catch (IOException | InterruptedException e) {
           throw new RuntimeException(e);
       }
    }
    public List<String> showPackageInfo(String packageName) {
        try {
            ensureCommandAvailable("pacman");
            return executor.executeCommand(new PacmanPackageInfoComand(packageName));
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void cleanCache() {
        try {
            ensureCommandAvailable("pacman");
            executor.executeInteractiveCommand(new PacmanCleanCacheComand());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void installAllUpdates() {
        try {
            ensureCommandAvailable("pacman");
            if (executor.isCommandAvailable("yay")) {
                executor.executeInteractiveCommand(new YayInstallAllUpdates());
            } else {
                System.out.println("yay is not installed; installing repo updates with pacman only.");
                executor.executeInteractiveCommand(new PacmanInstallAllUpdates());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<String> search(String packageName) {
        try {
            return searchPackages(packageName);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<String> checkUpdates() {
        try {
            return checkUpdate();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<String> showPackagesInfo() {
        try {
            ensureCommandAvailable("pacman");
            return executor.executeCommand(new PacmanShowPackagesInfoComand());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<String> packageInfo(String packageName) {
        return showPackageInfo(packageName);
    }

    private void ensureCommandAvailable(String commandName) {
        if (!executor.isCommandAvailable(commandName)) {
            throw new RuntimeException(commandName + " is not installed or is not available in PATH.");
        }
    }
}
