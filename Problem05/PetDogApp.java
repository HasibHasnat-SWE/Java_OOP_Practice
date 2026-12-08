class Dog {
    private String name;
    private int age;
    private final String breed;
    private int energy; // 0 to 100

    public Dog(String name, int age, String breed) {
        this(name, age, breed, 100);
    }

    public Dog(String name, int age, String breed, int energy) {
        this.name = name;
        this.age = Math.max(0, age);
        this.breed = breed;
        this.energy = Math.max(0, Math.min(100, energy));
    }

    public void bark() {
        System.out.println(this.name + " (" + this.breed + ") says: Woof! Woof!");
    }

    public void doSpin() {
        if (this.energy < 10) {
            System.out.println(this.name + " is too tired to do a spin.");
            return;
        }
        this.energy -= 10;
        System.out.println(this.name + " did a happy spin! Energy: " + this.energy);
    }

    public void run() {
        if (this.energy < 20) {
            System.out.println(this.name + " doesn't have enough energy to run.");
            return;
        }
        this.energy -= 20;
        System.out.println(this.name + " is running fast! Energy: " + this.energy);
    }

    public void eat(int energyGain) {
        if (energyGain <= 0) {
            System.out.println("Treat/meal energy gain must be positive.");
            return;
        }
        this.energy = Math.min(100, this.energy + energyGain);
        System.out.println(this.name + " ate some food and recovered energy. Energy: " + this.energy);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public String getBreed() {
        return this.breed;
    }

    public int getEnergy() {
        return this.energy;
    }
}

public class PetDogApp {

    public static void main(String[] args) {
        Dog myDog = new Dog("Max", 3, "Golden Retriever");

        myDog.bark();
        myDog.doSpin();
        myDog.run();
        myDog.eat(25);

        System.out.println("Name: " + myDog.getName()
                + " | Age: " + myDog.getAge()
                + " | Breed: " + myDog.getBreed()
                + " | Energy: " + myDog.getEnergy());
    }
}