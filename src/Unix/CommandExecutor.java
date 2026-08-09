package Unix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;

// Получаем какуе то команду и выполняем ее
public class CommandExecutor {
 
    public List<String> executeCommand(Command command) {
            
        List<String> result = new ArrayList<>();

        ProcessBuilder builder =
                new ProcessBuilder(command.getCommand());

        Process process = builder.start(); 
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line; 
        while ((line = reader.readLine()) != null) {
            result.add(line);
        }

        return result;
    }
}
