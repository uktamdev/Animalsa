package animals;

public class Fish extends Animal {

    protected String waterType;

    public Fish() {
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }

    public void eat() {
        System.out.println(name + " is eating underwater food.");
    }

    public void getVoice() {
        System.out.println(name + " makes no sound.");
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }

    public String toString() {
        return "Fish: " + name + ", water type: " + waterType;
    }
}
