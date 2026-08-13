package Unix;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CommandExecutor {
 
    public List<String> executeCommand(Command command) throws IOException, InterruptedException {
            
        List<String> result = new ArrayList<>();

        ProcessBuilder builder =
                new ProcessBuilder(command.getCommand());
        builder.redirectErrorStream(true);

        Process process = builder.start(); 
      
        
     try (
    BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))
) {
    String line;
    while ((line = reader.readLine()) != null) {
        result.add(line);
    }
}

        int exitCode = process.waitFor();
        if (exitCode != 0 && result.isEmpty()) {
            result.add("WARN: Command exited with code " + exitCode + ".");
        }
        return result;
    }

    public int executeInteractiveCommand(Command command) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder(command.getCommand());
        builder.inheritIO();

        Process process = builder.start();
        return process.waitFor();
    }

    public boolean isCommandAvailable(String commandName) {
        try {
            Process process = new ProcessBuilder("which", commandName).start();
            return process.waitFor() == 0;
        } catch (IOException e) {
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}
