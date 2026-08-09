package Unix;

public class PacmanCheckUpdate extends Command {
    public PacmanCheckUpdate() {
        command.add("pacman");
        command.add("-Qu");
    }
}
