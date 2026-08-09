package service;

import java.io.IOException;
import java.util.List;
import Unix.PacmanCheckUpdate;
import Unix.PacmanCleanCacheComand;
import Unix.PacmanFindUnusedPackagesComand;
import Unix.PacmanSearchComand;
import Unix.PacmanPackageInfoComand;
import Unix.PacmanShowInstalledPackage;
import Unix.CommandExecutor;

public class PacmanService implements Service  {

    private CommandExecutor executor = new CommandExecutor();

    public List<String> checkUpdate() throws IOException, InterruptedException {
        return executor.executeCommand(new PacmanCheckUpdate());
       
    }

    public List<String> findUnusedPackages() {
        try {
            return executor.executeCommand(new PacmanFindUnusedPackagesComand());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    
    public List<String> searchPackages(String packageName) throws IOException, InterruptedException {
        return executor.executeCommand(new PacmanSearchComand(packageName));
    }
    public List<String> showInstalledPackages() {
       try {
           return executor.executeCommand(new PacmanShowInstalledPackage());
       } catch (IOException | InterruptedException e) {
           throw new RuntimeException(e);
       }
    }
    public List<String> showPackageInfo(String packageName) {
        try {
            return executor.executeCommand(new PacmanPackageInfoComand(packageName));
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void cleanCache() {
        try {
            executor.executeCommand(new PacmanCleanCacheComand());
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'checkUpdates'");
    }

    @Override
    public List<String> showPackagesInfo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'showPackagesInfo'");
    }

    @Override
    public List<String> packageInfo(String packageName) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'packageInfo'");
    }
}

