package example.commands;

import example.script.ScriptExecutor;
import java.util.Scanner;

public class ExecuteScriptCommand extends BaseCommand {
    private final ScriptExecutor scriptExecutor;
    
    public ExecuteScriptCommand(ScriptExecutor scriptExecutor) {
        this.scriptExecutor = scriptExecutor;
    }
    
    @Override
    public String getName() {
        return "execute_script";
    }
    
    @Override
    public String getDescription() {
        return "execute script from file";
    }
    
    @Override
    protected void doExecute(String argument, Scanner scanner) {
        if (argument == null) {
            System.err.println("Error: specify file name");
            return;
        }
        
        scriptExecutor.executeScript(argument, scanner);
    }
}