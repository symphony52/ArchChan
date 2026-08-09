package Unix;

public class PacmanPackageInfoComand extends Command {
    public PacmanPackageInfoComand(String packageName) {
        command.add("pacman");
        command.add("-Qi");
        command.add(packageName);
    }
}
