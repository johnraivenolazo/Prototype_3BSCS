public class Horse implements Animal {
    private Integer legs;
    private String sound;
    private String food;
    private String color;

    public Horse(Integer legs, String sound, String food, String color) {
        this.legs = legs;
        this.sound = sound;
        this.food = food;
        this.color = color;
    }

    public Horse(Horse other) {
        this.legs = other.legs;
        this.sound = other.sound;
        this.food = other.food;
        this.color = other.color;
    }

    @Override
    public Horse clone() {
        return new Horse(this);
    }

    @Override
    public void makeSound() {
        System.out.println(sound);
    }

    @Override
    public String getType() {
        return "Horse";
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

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Horse{" +
            "legs=" + legs +
            ", sound='" + sound + '\'' +
            ", food='" + food + '\'' +
            ", color='" + color + '\'' +
            '}';
    }
}
