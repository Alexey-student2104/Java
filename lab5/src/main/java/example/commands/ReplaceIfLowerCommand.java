package example.commands;

import example.model.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ReplaceIfLowerCommand extends BaseCommand {
    
    @Override
    public String getName() {
        return "replace_if_lowe";
    }
    
    @Override
    public String getDescription() {
        return "заменить значение по ключу, если новое значение меньше старого";
    }
    
    @Override
    protected void doExecute(String argument, Scanner scanner) {
        if (argument == null || argument.equals("null")) {
            System.err.println("Ошибка: ключ не может быть null");
            return;
        }
        
        Integer key;
        try {
            key = Integer.parseInt(argument);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: ключ должен быть целым числом");
            return;
        }
        
        if (!collection.containsKey(key)) {
            System.err.println("Элемент с ключом " + key + " не найден");
            return;
        }
        
        City oldCity = collection.get(key);
        City newCity = readCity(scanner);
        
        if (newCity != null && newCity.compareTo(oldCity) < 0) {
            collection.replaceIfLower(key, newCity);
            System.out.println("Элемент заменён");
        } else if (newCity != null) {
            System.out.println("Новое значение не меньше старого");
        }
    }
    
    private City readCity(Scanner scanner) {
        String name = null;
        while (name == null || name.isEmpty()) {
            System.out.print("Название города: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) System.err.println("Ошибка: название не может быть пустым");
        }
        
        Double x = null;
        while (x == null) {
            System.out.print("Координата x: ");
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) throw new NumberFormatException();
                x = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: введите число");
            }
        }
        
        double y = 0;
        while (true) {
            System.out.print("Координата y: ");
            try {
                y = Double.parseDouble(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: введите число");
            }
        }
        Coordinates coordinates = new Coordinates(x, y);
        
        long area = 0;
        while (area <= 0) {
            System.out.print("Площадь (>0): ");
            try {
                area = Long.parseLong(scanner.nextLine().trim());
                if (area <= 0) System.err.println("Ошибка: площадь > 0");
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: введите число");
            }
        }
        
        Integer population = null;
        while (population == null || population <= 0) {
            System.out.print("Население (>0): ");
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) throw new NumberFormatException();
                population = Integer.parseInt(input);
                if (population <= 0) {
                    System.err.println("Ошибка: население > 0");
                    population = null;
                }
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: введите число");
            }
        }
        
        System.out.print("Высота над уровнем моря (Enter - null): ");
        String metersStr = scanner.nextLine().trim();
        Long metersAboveSeaLevel = metersStr.isEmpty() ? null : Long.parseLong(metersStr);
        
        System.out.print("Дата основания (yyyy-MM-dd, Enter - null): ");
        String dateStr = scanner.nextLine().trim();
        Date establishmentDate = null;
        if (!dateStr.isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                establishmentDate = sdf.parse(dateStr);
            } catch (Exception e) {
                System.err.println("Неверный формат, установлено null");
            }
        }
        
        Double timezone = null;
        while (timezone == null) {
            System.out.print("Часовой пояс (-13 < tz ≤ 15): ");
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) throw new NumberFormatException();
                timezone = Double.parseDouble(input);
                if (timezone <= -13 || timezone > 15) {
                    System.err.println("Ошибка: диапазон (-13, 15]");
                    timezone = null;
                }
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: введите число");
            }
        }
        
        StandardOfLiving standardOfLiving = null;
        while (standardOfLiving == null) {
            System.out.println("Доступные значения: " + StandardOfLiving.getAvailableValues());
            System.out.print("Уровень жизни: ");
            try {
                String input = scanner.nextLine().trim().toUpperCase();
                if (input.isEmpty()) throw new IllegalArgumentException();
                standardOfLiving = StandardOfLiving.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.err.println("Ошибка: неверное значение");
            }
        }
        
        System.out.print("Возраст правителя (Enter - null): ");
        String ageStr = scanner.nextLine().trim();
        Human governor = null;
        if (!ageStr.isEmpty()) {
            try {
                long age = Long.parseLong(ageStr);
                if (age > 0) governor = new Human(age);
            } catch (NumberFormatException e) {
                System.err.println("Неверный возраст");
            }
        }
        
        return new City(name, coordinates, area, population, metersAboveSeaLevel,
                       establishmentDate, timezone, standardOfLiving, governor);
    }
}