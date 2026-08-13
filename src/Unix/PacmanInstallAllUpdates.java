package Unix;

public class PacmanInstallAllUpdates extends Command {
    public PacmanInstallAllUpdates() {
        command.add("sudo");
        command.add("pacman");
        command.add("-Syu");
    }
}
