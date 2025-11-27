import animals.*;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];

        animals[0] = new Dog("Rex", 5, 20.5, true, "German Shepherd");
        animals[1] = new Pigeon("Sky", 2, 0.4, "grey", "Rock Pigeon");
        animals[2] = new Blowfish("Puffy", 1, 0.3, "salt", true);

        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }

        System.out.println("----------------------");
        for (int i = 0; i < animals.length; i++) {
            System.out.println(animals[i].toString());
            animals[i].eat();
            animals[i].getVoice();

            if (animals[i] instanceof Dog) {
                ((Dog) animals[i]).fetch();
            }

            if (animals[i] instanceof Pigeon) {
                ((Pigeon) animals[i]).flyAround();
            }

            if (animals[i] instanceof Blowfish) {
                ((Blowfish) animals[i]).inflate();
            }

            System.out.println("----------------------");

            AnimalBehavior[] behaviors = new AnimalBehavior[3];
            behaviors[0] = (AnimalBehavior) animals[0];
            behaviors[1] = (AnimalBehavior) animals[1];
            behaviors[2] = (AnimalBehavior) animals[2];


            System.out.println("------ SLEEP METHODS ------");
            behaviors[0].sleep();
            behaviors[1].sleep();
            behaviors[2].sleep();



        }
    }
}
