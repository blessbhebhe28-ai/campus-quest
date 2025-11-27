package core;

public class Student {
    private String name;
    private int energy = 100;

    public Student(String name) {
        this.name = name;
    }

    // TODO: add method decreaseEnergy(int amount)
    // TODO: add method increaseEnergy(int amount)
    // TODO: add method increaseKnowledge(int amount)
    // TODO: add method getKnowledge(int amount)

    public String getName() {
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setName(String newName) {
        name = newName;
    }
}
