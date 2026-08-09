package Unix;

import java.util.ArrayList;
import java.util.List;

public abstract class Command {

     protected List<String> command = new ArrayList<>();

    public List<String> getCommand() {
        return command;
    }
}
