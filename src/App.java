import java.util.Scanner;


public class App {
    public static void main(String[] args) throws Exception {
     Scanner scanner = new Scanner(System.in);

		CommandHandler handler = new CommandHandler();

System.out.print("Choose command: ");
String command = scanner.nextLine();

handler.handle(command);
    }
}
