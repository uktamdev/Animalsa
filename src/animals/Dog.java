package animals;

public class Dog extends Mammal {

    private String breed;

    public Dog() {
    }

    public Dog(String name, int age, double weight, boolean hasFur, String breed) {
        super(name, age, weight, hasFur);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name, true);
        this.breed = breed;
    }

    public void eat() {
        System.out.println(name + " eats dog food.");
    }

    public void getVoice() {
        System.out.println(name + " barks.");
    }

    public void fetch() {
        System.out.println(name + " is fetching a ball.");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String toString() {
        return "Dog: " + name + ", breed: " + breed;
    }
}
