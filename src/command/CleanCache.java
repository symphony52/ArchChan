package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class CleanCache { 

    private PacmanService pacmanService = new PacmanService();
    
    public List<String> CleanCache(){ 
         return pacmanService.cleanCache(); 

    }
}
