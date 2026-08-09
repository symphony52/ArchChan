package command;
import service.PacmanService;
import java.util.List;
import java.util.Scanner;

public class ShowPackageInfo { 

    private PacmanService pacmanService = new PacmanService();
    private Scanner scanner = new Scanner(System.in);
    
    public List<String> ShowPackageInfo(){ 
         String packageName = scanner.nextLine();
         return pacmanService.showPackageInfo(packageName); 

    }
}
