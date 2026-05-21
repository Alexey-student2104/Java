package example.model;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class City implements Comparable<City> {
    private int id;
    private String name;
    private Coordinates coordinates;
    private LocalDateTime creationDate;
    private long area;
    private Integer population;
    private Long metersAboveSeaLevel;
    private Date establishmentDate;
    private Double timezone;
    private StandardOfLiving standardOfLiving;
    private Human governor;
    
    public City(String name, Coordinates coordinates, long area, Integer population,
                Long metersAboveSeaLevel, Date establishmentDate, Double timezone,
                StandardOfLiving standardOfLiving, Human governor) {
        this.id = (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = LocalDateTime.now();
        this.area = area;
        this.population = population;
        this.metersAboveSeaLevel = metersAboveSeaLevel;
        this.establishmentDate = establishmentDate;
        this.timezone = timezone;
        this.standardOfLiving = standardOfLiving;
        this.governor = governor;
    }
    
    public City(int id, String name, Coordinates coordinates, LocalDateTime creationDate,
                long area, Integer population, Long metersAboveSeaLevel, Date establishmentDate,
                Double timezone, StandardOfLiving standardOfLiving, Human governor) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        this.creationDate = creationDate;
        this.area = area;
        this.population = population;
        this.metersAboveSeaLevel = metersAboveSeaLevel;
        this.establishmentDate = establishmentDate;
        this.timezone = timezone;
        this.standardOfLiving = standardOfLiving;
        this.governor = governor;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public Coordinates getCoordinates() { return coordinates; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }
    public long getArea() { return area; }
    public Integer getPopulation() { return population; }
    public Long getMetersAboveSeaLevel() { return metersAboveSeaLevel; }
    public Date getEstablishmentDate() { return establishmentDate; }
    public Double getTimezone() { return timezone; }
    public StandardOfLiving getStandardOfLiving() { return standardOfLiving; }
    public Human getGovernor() { return governor; }
    
    @Override
    public int compareTo(City other) {
        return Integer.compare(this.id, other.id);
    }
    
    @Override
    public String toString() {
        return String.format("City{id=%d, name='%s', population=%d, timezone=%.1f}",
            id, name, population, timezone);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return id == city.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}