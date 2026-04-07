public class Cow implements Animal {
    private Integer legs;
    private String sound;
    private String food;

    public Cow(Integer legs, String sound, String food) {
        this.legs = legs;
        this.sound = sound;
        this.food = food;
    }

    public Cow(Cow other) {
        this.legs = other.legs;
        this.sound = other.sound;
        this.food = other.food;
    }

    @Override
    public Cow clone() {
        return new Cow(this);
    }

    @Override
    public void makeSound() {
        System.out.println(sound);
    }

    @Override
    public String getType() {
        return "Cow";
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

    @Override
    public String toString() {
        return "Cow{" +
            "legs=" + legs +
            ", sound='" + sound + '\'' +
            ", food='" + food + '\'' +
            '}';
    }
}
