package animals;

public class Mammal extends Animal {

    protected boolean hasFur;

    public Mammal() {
    }

    public Mammal(String name, int age, double weight, boolean hasFur) {
        super(name, age, weight);
        this.hasFur = hasFur;
    }

    public Mammal(String name, boolean hasFur) {
        super(name);
        this.hasFur = hasFur;
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void getVoice() {
        System.out.println(name + " makes a sound.");
    }

    public boolean getHasFur() {
        return hasFur;
    }

    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }

    public String toString() {
        return "Mammal: " + name + ", age: " + age + ", weight: " + weight + ", hasFur: " + hasFur;
    }
}
