package animals;

public class Dog extends Mammal implements AnimalBehavior {
 {
 }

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
    public void sleep() {
        System.out.println(name + " is sleeping like a dog.");
    }
    public void move() {
        System.out.println(name + " runs.");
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
