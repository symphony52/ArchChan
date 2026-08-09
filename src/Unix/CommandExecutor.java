package Unix;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// Получаем какуе то команду и выполняем ее
public class CommandExecutor {
 
    public List<String> executeCommand(Command command) throws IOException, InterruptedException {
            
        List<String> result = new ArrayList<>();

        ProcessBuilder builder =
                new ProcessBuilder(command.getCommand());

        Process process = builder.start(); 
      
        
     try (
    BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
    BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()))
) {
    String line;
    while ((line = reader.readLine()) != null) {
        result.add(line);
    }
    while ((line = errorReader.readLine()) != null) {
        result.add(line);
    }
}

  process.waitFor();
        return result;
    }
}
