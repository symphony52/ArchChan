package Unix;

public class PacmanShowPackagesInfoComand extends Command {
    public PacmanShowPackagesInfoComand() {
        command.add("pacman");
        command.add("-Qi");
    }
}
