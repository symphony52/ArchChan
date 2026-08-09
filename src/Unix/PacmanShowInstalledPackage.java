package Unix;

public class PacmanShowInstalledPackage extends Command {
    public PacmanShowInstalledPackage() {
        command.add("pacman");
        command.add("-Q");
    }
}
