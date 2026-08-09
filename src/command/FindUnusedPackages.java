package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class FindUnusedPackages { 

    private PacmanService pacmanService = new PacmanService();
    
    public List<String> FindUnusedPackages(){ 
         return pacmanService.findUnusedPackages(); 

    }
}
