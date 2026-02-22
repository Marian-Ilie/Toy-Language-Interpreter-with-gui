package view;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class TextMenu {
    private final Map<String, Command> commands;

    public TextMenu() {
        commands = new HashMap<>();
    }
    public void addCommand(Command c){
        commands.put(c.getKey(), c);
    }

    private void printMenu(){
        for(Command c: commands.values()){
            System.out.println(c.getKey()+ ". " + c.getDescription());
        }
    }
    public void showMenu(){
        Scanner scanner = new Scanner(System.in);
        while(true){
            printMenu();
            System.out.print("Input your choice: ");
            String key = scanner.nextLine();
            Command command = commands.get(key);
            if(command == null){
                System.out.println(key + " is not a valid command");
                continue;
            }
            if (key.equals("0")) {
                System.out.println("Exit program.");
                return;
            }
            command.execute();
        }
    }

}
