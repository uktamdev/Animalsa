package animals;

public class Blowfish extends Fish {

    private boolean poisonous;

    public Blowfish() {
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name, boolean poisonous) {
        super(name, "salt");
        this.poisonous = poisonous;
    }

    public void eat() {
        System.out.println(name + " is eating small sea creatures.");
    }

    public void getVoice() {
        System.out.println(name + " makes bubble sounds.");
    }

    public void inflate() {
        System.out.println(name + " is inflating itself.");
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    public void setPoisonous(boolean poisonous) {
        this.poisonous = poisonous;
    }

    public String toString() {
        return "Blowfish: " + name + ", poisonous: " + poisonous;
    }
}
