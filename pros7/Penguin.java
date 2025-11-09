package metier;

public class Dolphin extends Aquatic {
    protected float swimmingSpeed;

    public Dolphin() {}

    public Dolphin(String nom, String famille, int age, String habitat, float swimmingSpeed) {
        super(nom, famille, age, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }
    public double getDivingDepth() {
        return divingDepth;
    }

    @Override
    public String toString() {
        return super.toString() + ", swimmingSpeed=" + swimmingSpeed;
    }
}
