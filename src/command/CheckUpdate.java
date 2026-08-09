package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class CheckUpdate { 

    private PacmanService pacmanService = new PacmanService();
    
    public List<String> CheckUpdates(){ 
         return pacmanService.checkUpdate(); 

    }
}
