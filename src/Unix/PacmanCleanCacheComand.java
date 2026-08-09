package Unix;

public class PacmanCleanCacheComand extends Command {
    public PacmanCleanCacheComand() {
        command.add("pacman");
        command.add("-Sc");
    }
}
