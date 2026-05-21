package example.commands;

import example.collection.CityCollection;
import java.util.Scanner;

public abstract class BaseCommand implements Command {
    protected CityCollection collection;
    
    public void setCollection(CityCollection collection) {
        this.collection = collection;
    }
    
    @Override
    public void execute(String argument, Scanner scanner, Object... dependencies) {
        if (dependencies.length > 0 && dependencies[0] instanceof CityCollection) {
            this.collection = (CityCollection) dependencies[0];
        }
        doExecute(argument, scanner);
    }
    
    protected abstract void doExecute(String argument, Scanner scanner);
}