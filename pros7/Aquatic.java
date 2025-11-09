package metier;

public class Aquatic extends Animal {
    protected String habitat;

    public Aquatic() {}

    public Aquatic(String nom, String famille, int age, String habitat) {
        super(nom, famille, age);
        this.habitat = habitat;
    }

    public void swim() {
        System.out.println("This aquatic animal is swimming.");
    }

    @Override
    public String toString() {
        return super.toString() + ", habitat='" + habitat + "'";
    }
    public abstract void swim();

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aquatic a = (Aquatic) o;
        return name.equals(a.name) && age == a.age && habitat.equals(a.habitat);
    }
}
