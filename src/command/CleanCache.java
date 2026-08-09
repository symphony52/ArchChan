package command;
import service.PacmanService;


public class CleanCache { 

   private PacmanService pacmanService;

    public CleanCache(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }
    public void CleanCache(){ 
         pacmanService.cleanCache(); 

    }
}
