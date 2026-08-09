package command;

import java.util.List;

import service.PacmanService;
public class SearchPackage {

    private PacmanService pacmanService;

    public SearchPackage(PacmanService pacmanService) {
        this.pacmanService = pacmanService;
    }

    public List<String> searchPackages(String packageName) {
        return pacmanService.search(packageName);
    }
}