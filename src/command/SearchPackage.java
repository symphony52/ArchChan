package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class SearchPackage { 

    private PacmanService pacmanService = new PacmanService();
    private Scanner scanner = new Scanner(System.in);
    
    public List<String> SearchPackages(){ 
         String packageName = scanner.nextLine();
         return pacmanService.searchPackage(packageName); 

    }
}
