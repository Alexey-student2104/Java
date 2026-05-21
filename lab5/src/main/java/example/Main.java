package example;

import example.collection.CityCollection;
import example.commands.*;
import example.script.ScriptExecutor;
import example.xml.XMLParser;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Ошибка: Не указан путь к файлу данных.");
            System.err.println("Использование: java -jar lab5-1.0.jar cities.xml");
            System.exit(1);
        }

        String fileName = args[0];
        CityCollection collection = new CityCollection();
        XMLParser parser = new XMLParser();

        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName))) {
            collection = parser.loadCollection(bis);
            collection.setFileName(fileName);
            System.out.println("Коллекция загружена из: " + fileName);
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден. Создана новая коллекция.");
            collection.setFileName(fileName);
        } catch (Exception e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
        }

        CommandManager commandManager = new CommandManager();
        ScriptExecutor scriptExecutor = new ScriptExecutor(commandManager, collection);
        
        HelpCommand help = new HelpCommand();
        InfoCommand info = new InfoCommand();
        ShowCommand show = new ShowCommand();
        InsertCommand insert = new InsertCommand();
        UpdateCommand update = new UpdateCommand();
        RemoveKeyCommand removeKey = new RemoveKeyCommand();
        ClearCommand clear = new ClearCommand();
        SaveCommand save = new SaveCommand();
        ExecuteScriptCommand executeScript = new ExecuteScriptCommand(scriptExecutor);
        ExitCommand exit = new ExitCommand();
        ReplaceIfLowerCommand replaceIfLower = new ReplaceIfLowerCommand();
        RemoveGreaterKeyCommand removeGreaterKey = new RemoveGreaterKeyCommand();
        RemoveLowerKeyCommand removeLowerKey = new RemoveLowerKeyCommand();
        MinByGovernorCommand minByGovernor = new MinByGovernorCommand();
        CountByTimezoneCommand countByTimezone = new CountByTimezoneCommand();
        PrintFieldAscendingTimezoneCommand printFieldAscendingTimezone = new PrintFieldAscendingTimezoneCommand();

        info.setCollection(collection);
        show.setCollection(collection);
        insert.setCollection(collection);
        update.setCollection(collection);
        removeKey.setCollection(collection);
        clear.setCollection(collection);
        save.setCollection(collection);
        replaceIfLower.setCollection(collection);
        removeGreaterKey.setCollection(collection);
        removeLowerKey.setCollection(collection);
        minByGovernor.setCollection(collection);
        countByTimezone.setCollection(collection);
        printFieldAscendingTimezone.setCollection(collection);

        commandManager.register(help);
        commandManager.register(info);
        commandManager.register(show);
        commandManager.register(insert);
        commandManager.register(update);
        commandManager.register(removeKey);
        commandManager.register(clear);
        commandManager.register(save);
        commandManager.register(executeScript);
        commandManager.register(exit);
        commandManager.register(replaceIfLower);
        commandManager.register(removeGreaterKey);
        commandManager.register(removeLowerKey);
        commandManager.register(minByGovernor);
        commandManager.register(countByTimezone);
        commandManager.register(printFieldAscendingTimezone);

        Scanner scanner = new Scanner(System.in);
        
        // Выводим список команд при запуске
        help.execute(null, scanner, commandManager);
        
        boolean shouldExit = false;
        while (!shouldExit) {
            System.out.print("> ");
            
            if (!scanner.hasNextLine()) {
                System.out.println("\nЗавершение работы");
                break;
            }
            
            String input = scanner.nextLine();
            
            if (input.trim().isEmpty()) {
                System.out.println("Введите команду");
                continue;
            }
            
            shouldExit = commandManager.execute(input, scanner, collection, commandManager);
        }
        
        scanner.close();
    }
}