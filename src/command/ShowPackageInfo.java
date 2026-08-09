package command;

import service.PacmanService;
import java.util.List;

public class ShowPackageInfo {

    private PacmanService pacmanService;

    public ShowPackageInfo(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }

    public List<String> showPackageInfo(String packageName) {
        return pacmanService.showPackageInfo(packageName);
    }
}