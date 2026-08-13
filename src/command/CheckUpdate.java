package command;
import java.io.IOException;
import java.util.List;

import service.PacmanService;

public class CheckUpdate { 

      private PacmanService pacmanService;

    public CheckUpdate(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }
    public List<String> CheckUpdates() throws IOException, InterruptedException { 
         return pacmanService.checkUpdate(); 

    }

    public void InstallAllUpdates() {
         pacmanService.installAllUpdates();
    }
}
