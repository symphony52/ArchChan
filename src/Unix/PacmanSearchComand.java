package Unix;

public class PacmanSearchComand extends Command {
    public PacmanSearchComand(String packageName) {
        command.add("pacman");
        command.add("-Ss");
        command.add(packageName);
    }
  
}
