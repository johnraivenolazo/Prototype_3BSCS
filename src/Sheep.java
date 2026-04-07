public class Sheep implements Animal {
    private Integer legs;
    private String sound;
    private String food;
    private String name;

    public Sheep(Integer legs, String sound, String food, String name) {
        this.legs = legs;
        this.sound = sound;
        this.food = food;
        this.name = name;
    }

    public Sheep(Sheep other) {
        this.legs = other.legs;
        this.sound = other.sound;
        this.food = other.food;
        this.name = other.name;
    }

    @Override
    public Sheep clone() {
        return new Sheep(this);
    }

    @Override
    public void makeSound() {
        System.out.println(sound);
    }

    @Override
    public String getType() {
        return "Sheep";
    }

    public Integer getLegs() {
        return legs;
    }

    public void setLegs(Integer legs) {
        this.legs = legs;
    }

    public String getSound() {
        return sound;
    }

    public void setSound(String sound) {
        this.sound = sound;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Sheep{" +
            "legs=" + legs +
            ", sound='" + sound + '\'' +
            ", food='" + food + '\'' +
            ", name='" + name + '\'' +
            '}';
    }
}
