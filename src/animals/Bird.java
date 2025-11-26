package animals;

public class Bird extends Animal {

    protected String featherColor;

    public Bird() {
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    public void eat() {
        System.out.println(name + " is eating seeds.");
    }

    public void getVoice() {
        System.out.println(name + " is chirping.");
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    public String toString() {
        return "Bird: " + name + ", feather color: " + featherColor;
    }
}
