package example.xml;

import example.collection.CityCollection;
import example.model.*;
import javax.xml.stream.*;
import java.io.BufferedInputStream;

public class XMLParser {
    
    public CityCollection loadCollection(BufferedInputStream bis) throws Exception {
        CityCollection collection = new CityCollection();
        XMLInputFactory factory = XMLInputFactory.newInstance();
        XMLStreamReader reader = factory.createXMLStreamReader(bis);
        
        City currentCity = null;
        Integer currentKey = null;
        StringBuilder currentValue = new StringBuilder();
        
        while (reader.hasNext()) {
            int event = reader.next();
            
            switch (event) {
                case XMLStreamConstants.START_ELEMENT:
                    currentValue.setLength(0);
                    String tag = reader.getLocalName();
                    if (tag.equals("city")) {
                        String keyAttr = reader.getAttributeValue(null, "key");
                        if (keyAttr != null) {
                            currentKey = Integer.parseInt(keyAttr);
                        }
                        currentCity = new City(0, "", null, null, 0, 0, null, null, 0.0, null, null);
                    }
                    break;
                    
                case XMLStreamConstants.CHARACTERS:
                    currentValue.append(reader.getText());
                    break;
                    
                case XMLStreamConstants.END_ELEMENT:
                    String tagName = reader.getLocalName();
                    String value = currentValue.toString().trim();
                    
                    if (currentCity != null && currentKey != null) {
                        switch (tagName) {
                            case "id":
                                currentCity.setId(Integer.parseInt(value));
                                break;
                            case "name":
                                currentCity = new City(
                                    currentCity.getId(), value, currentCity.getCoordinates(),
                                    currentCity.getCreationDate(), currentCity.getArea(),
                                    currentCity.getPopulation(), currentCity.getMetersAboveSeaLevel(),
                                    currentCity.getEstablishmentDate(), currentCity.getTimezone(),
                                    currentCity.getStandardOfLiving(), currentCity.getGovernor()
                                );
                                break;
                            case "area":
                                java.lang.reflect.Field areaField = City.class.getDeclaredField("area");
                                areaField.setAccessible(true);
                                areaField.setLong(currentCity, Long.parseLong(value));
                                break;
                            case "population":
                                java.lang.reflect.Field popField = City.class.getDeclaredField("population");
                                popField.setAccessible(true);
                                popField.set(currentCity, Integer.parseInt(value));
                                break;
                            case "timezone":
                                java.lang.reflect.Field tzField = City.class.getDeclaredField("timezone");
                                tzField.setAccessible(true);
                                tzField.set(currentCity, Double.parseDouble(value));
                                break;
                            case "standardOfLiving":
                                java.lang.reflect.Field solField = City.class.getDeclaredField("standardOfLiving");
                                solField.setAccessible(true);
                                solField.set(currentCity, StandardOfLiving.valueOf(value));
                                break;
                            case "city":
                                if (currentKey != null && currentCity != null) {
                                    collection.put(currentKey, currentCity);
                                }
                                break;
                        }
                    }
                    break;
            }
        }
        
        reader.close();
        return collection;
    }
}