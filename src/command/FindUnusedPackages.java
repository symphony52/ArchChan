package command;
import service.PacmanService;
import java.util.List;


public class FindUnusedPackages { 

 private PacmanService pacmanService;

    public FindUnusedPackages(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }

    public List<String> FindUnusedPackages(){ 
         return pacmanService.findUnusedPackages(); 

    }
}
