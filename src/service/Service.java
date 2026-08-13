package service;

import java.util.List;

public interface Service {

    public List<String> search(String packageName);

    public List<String> checkUpdates() ;
    public List<String> showInstalledPackages() ;

     public List<String> showPackagesInfo() ;

    public List<String> packageInfo(String packageName) ;

    public List<String> findUnusedPackages() ;

    public void cleanCache() ;

    public void installAllUpdates() ;

}
