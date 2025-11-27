package animals;

public class Pigeon extends Bird implements AnimalBehavior {

    private String species;

    public Pigeon() {
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name, "grey");
        this.species = species;
    }

    public void eat() {
        System.out.println(name + " is eating grains.");
    }

    public void getVoice() {
        System.out.println(name + " says coo coo.");
    }

    public void flyAround() {
        System.out.println(name + " is flying around.");
    }
    public void move() {
        System.out.println(name + " flies.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping like a pigeon.");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String toString() {
        return "Pigeon: " + name + ", species: " + species;
    }
}
