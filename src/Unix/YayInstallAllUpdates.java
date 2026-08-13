package Unix;

public class YayInstallAllUpdates extends Command {
    public YayInstallAllUpdates() {
        command.add("yay");
        command.add("-Syu");
    }
}
