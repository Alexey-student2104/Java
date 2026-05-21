package example.commands;

import example.model.City;
import java.io.FileOutputStream;
import java.util.Scanner;

public class SaveCommand extends BaseCommand {
    
    @Override
    public String getName() {
        return "save";
    }
    
    @Override
    public String getDescription() {
        return "сохранить коллекцию в файл";
    }
    
    @Override
    protected void doExecute(String argument, Scanner scanner) {
        if (collection.getFileName() == null) {
            System.err.println("Ошибка: не указан файл для сохранения");
            return;
        }
        
        try (FileOutputStream fos = new FileOutputStream(collection.getFileName())) {
            String xml = toXML();
            fos.write(xml.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            System.out.println("Коллекция сохранена в: " + collection.getFileName());
        } catch (Exception e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }
    
    private String toXML() {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<cities>\n");
        
        for (var entry : collection.getCollection().entrySet()) {
            xml.append("  <city key=\"").append(entry.getKey()).append("\">\n");
            City c = entry.getValue();
            xml.append("    <id>").append(c.getId()).append("</id>\n");
            xml.append("    <name>").append(escapeXML(c.getName())).append("</name>\n");
            xml.append("    <area>").append(c.getArea()).append("</area>\n");
            xml.append("    <population>").append(c.getPopulation()).append("</population>\n");
            xml.append("    <timezone>").append(c.getTimezone()).append("</timezone>\n");
            xml.append("    <standardOfLiving>").append(c.getStandardOfLiving()).append("</standardOfLiving>\n");
            xml.append("  </city>\n");
        }
        
        xml.append("</cities>");
        return xml.toString();
    }
    
    private String escapeXML(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;");
    }
}