public class TestAnimal {
    public static void main(String[] args) {
        AnimalRegistry registry = new AnimalRegistry();

        Animal sheepA = registry.createSheep("Shaun");
        Animal sheepB = registry.createSheep("Dolly");
        Animal cow = registry.createCow();
        Animal horse = registry.createHorse();

        System.out.println("--- Created Animals ---");
        System.out.println(sheepA);
        System.out.println(sheepB);
        System.out.println(cow);
        System.out.println(horse);

        System.out.println("\n--- Sounds ---");
        sheepA.makeSound();
        sheepB.makeSound();
        cow.makeSound();
        horse.makeSound();

        System.out.println("\n--- Type Checks ---");
        System.out.println(sheepA.getType());
        System.out.println(cow.getType());
        System.out.println(horse.getType());

        // Demonstrate clone independence by mutating one cloned sheep.
        Sheep castSheepA = (Sheep) sheepA;
        Sheep castSheepB = (Sheep) sheepB;
        castSheepA.setFood("Corn");

        System.out.println("\n--- Clone Independence ---");
        System.out.println("Sheep A food: " + castSheepA.getFood());
        System.out.println("Sheep B food: " + castSheepB.getFood());
    }
}
