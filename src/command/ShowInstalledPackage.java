package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class ShowInstalledPackage { 

    private PacmanService pacmanService = new PacmanService();
    
    public List<String> ShowInstalledPackages(){ 
         return pacmanService.showInstalledPackages(); 

    }
}
