package command;
import service.PacmanService;
import java.util.List;

public class ShowInstalledPackage { 
  private PacmanService pacmanService;

    public ShowInstalledPackage(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }

    public List<String> ShowInstalledPackages(){ 
         return pacmanService.showInstalledPackages(); 

    }
}
