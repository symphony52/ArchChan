package Unix;

public class PacmanFindUnusedPackagesComand extends Command {
    public PacmanFindUnusedPackagesComand() {
        command.add("pacman");
        command.add("-Qtdq");
    }
}
