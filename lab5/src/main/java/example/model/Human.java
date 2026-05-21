package example.model;

public class Human {
    private long age;
    
    public Human(long age) {
        this.age = age;
    }
    
    public long getAge() { return age; }
    
    @Override
    public String toString() {
        return "Human{age=" + age + "}";
    }
}