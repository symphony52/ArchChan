package service;

import java.util.List;
import java.util.Scanner;
import Unix.PacmanCheckUpdate;
import Unix.PacmanCleanCacheComand;
import Unix.PacmanFindUnusedPackagesComand;
import Unix.PacmanSearchComand;
import Unix.PacmanPackageInfoComand;
import Unix.PacmanShowInstalledPackage;
import Unix.PacmanShowPackagesInfoComand;

public class PacmanService implements Service  {

    public List<String> checkUpdates() {
        return executor.execute (new PacmanCheckUpdate());
       
    }

    public List<String> showInstalledPackages() {
        return execute (new PacmanShowInstalledPackage());
    }

    public List<String> findUnusedPackages() {
        return executor.execute (new PacmanFindUnusedPackagesComand());
    }

    public List<String> cleanCache() {
        return execute (new PacmanCleanCacheComand());
    }
}


