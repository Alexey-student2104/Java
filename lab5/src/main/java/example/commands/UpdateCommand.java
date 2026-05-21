package example.commands;

import example.collection.CityCollection;
import example.model.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;

public class UpdateCommand extends BaseCommand {
    
    @Override
    public String getName() {
        return "update";
    }
    
    @Override
    public String getDescription() {
        return "обновить элемент по id (id и дата создания не меняются)";
    }
    
    @Override
    protected void doExecute(String argument, Scanner scanner) {
        if (argument == null) {
            System.err.println("Ошибка: укажите id");
            return;
        }
        
        int id;
        try {
            id = Integer.parseInt(argument);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: id должен быть целым числом");
            return;
        }
        
        City oldCity = collection.getAll().stream()
            .filter(c -> c.getId() == id)
            .findFirst()
            .orElse(null);
        
        if (oldCity == null) {
            System.err.println("Ошибка: элемент с id " + id + " не найден");
            return;
        }
        
        final int ORIGINAL_ID = oldCity.getId();
        final LocalDateTime ORIGINAL_CREATION_DATE = oldCity.getCreationDate();
        
        City newCity = readCity(scanner);
        
        if (newCity != null) {
            newCity.setId(ORIGINAL_ID);
            newCity.setCreationDate(ORIGINAL_CREATION_DATE);
            collection.updateById(id, newCity);
            System.out.println("Элемент с id " + id + " обновлён (id и дата создания сохранены)");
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