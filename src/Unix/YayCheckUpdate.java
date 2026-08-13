package Unix;

public class YayCheckUpdate extends Command {
    public YayCheckUpdate() {
        command.add("yay");
        command.add("-Qua");
    }
}
